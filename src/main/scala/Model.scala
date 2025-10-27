case class Task(id:String, title:String, completed:Boolean, createdAt:Long)

sealed trait TaskEvent

case class TaskCreated(task:Task) extends TaskEvent
case class TaskCompleted(id:String) extends TaskEvent
case class TaskUncompleted(id:String) extends TaskEvent

case class TaskManager(events:List[TaskEvent]){

  def allTasks:List[Task]=
    events.foldLeft[List[Task]](Nil)(
      (x,xs)=> 
        xs match{
          case TaskCreated(task:Task)=>
            x.appended(task)
          case TaskCompleted(id:String)=>
            x
          case TaskUncompleted(id:String)=>
            x
        }
      )

  def addTask(task:Task):TaskManager={
    val newTask=TaskCreated(task)
    TaskManager(newTask::events)
  }

  def completeTask(id:String):TaskManager={
    val newEvents=events.foldLeft[List[TaskEvent]](Nil)(
      (x,xs)=> 
        xs match{
          case TaskCreated(task:Task)=>
            if (task.id==id) {
              x.appended(TaskCreated(Task(task.id, task.title, true,task.createdAt)))
            } else {
              x.appended(xs)
            }
          case TaskCompleted(id:String)=>
            x.appended(xs)
          case TaskUncompleted(id:String)=>
            x.appended(xs)
        }
      )
    TaskManager(TaskCompleted(id)::newEvents)
  }
}
