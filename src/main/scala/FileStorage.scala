import scala.io.Source
import java.io.PrintWriter
import java.io.FileReader
import scala.util.Try
import scala.util.control.Exception.Catch
import java.io.BufferedReader
import scala.util.Using
import java.io.File

object FileStorage{
  def saveEvents(events:List[TaskEvent], filename:String):Unit={
    val printWriter=new PrintWriter(filename)
    events.foreach(
      (xs:TaskEvent)=>
        printWriter.write(eventToString(xs))
      )
    printWriter.close()
  }


  def loadEvents(filename: String):  List[TaskEvent] = {
    val file = new File(filename)
    if (!file.exists()) {
      List.empty[TaskEvent]  
    } else {
      val reader=new BufferedReader(new FileReader(filename)) 
      val result = Iterator
          .continually(reader.readLine())
          .takeWhile(_ != null)
          .map(stringToEvent) 
          .toList
      reader.close()  
      result
    }
  }

  def eventToString(event:TaskEvent):String=
    event match{
      case TaskCreated(task:Task)=>
          task.id+"|"+task.title+"|"+task.completed+"|"+task.createdAt+"\n"
      case TaskCompleted(id:String)=>
          id+"|Completed"+"\n"
      case TaskUncompleted(id:String)=>
          id+"|UnCompleted"+"\n"
    }

  def stringToEvent(string:String):TaskEvent={
    val line = string.split('|').toList  
    line match {
      case id :: "Completed" :: Nil =>
        TaskCompleted(id)
      case id :: "UnCompleted" :: Nil =>
        TaskUncompleted(id)
      case id :: title :: completed :: timestamp :: Nil =>
        TaskCreated(Task(id, title, completed.toBoolean, timestamp.toLong))
      case _ => 
        throw new Exception(s"Invalid event format: $string")
    }
  }
}
