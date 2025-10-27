import java.time.LocalDateTime

class TaskService(filename:String, var id:Int=0){
  def loadManager():TaskManager=
    TaskManager(FileStorage.loadEvents(filename))
    
  def saveManager(manager:TaskManager):Unit=
    FileStorage.saveEvents(manager.events,filename)
    
  def addTask(title:String):TaskManager={
    val newId=id
    id+=1
    val current = loadManager().addTask(Task(newId.toString(), title, false, System.currentTimeMillis()))
    saveManager(current)
    current
  }
  
  def completeTask(id:String):TaskManager={
    val current=loadManager().completeTask(id)
    saveManager(current)
    current
  }
  
  def listTasks():List[TaskEvent]=
    loadManager().events
    
  def listPending():List[TaskEvent]=
    listTasks().filter(
      x=>
        x match{
          case TaskCompleted(id) => 
            false
          case TaskUncompleted(id) => 
            false
          case TaskCreated(task)=>
            task.completed==false
        } 
      )
}
