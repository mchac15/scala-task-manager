import scala.io.StdIn

object TaskApp extends App {
  val service = new TaskService("tasks.txt")
  
  println("=" * 50)
  println("          Task Manager - Event Sourcing")
  println("=" * 50)
  println("\nCommands: add, list, complete, pending, quit")
  println()
  
  var quit=false
  while(!quit){
    print("> ")
    val line=StdIn.readLine()
    if (line != null) {  
      line.trim.toLowerCase match{
        case "add"=>
          print("Enter title: ")
          val title=StdIn.readLine()
          if (title != null && title.trim.nonEmpty) {
            service.addTask(title)
            println(s"✓ Task added: $title")
          } else {
            println("✗ Task title cannot be empty")
          }
          
        case "list"=>
          val tasks = service.listTasks()
          if (tasks.isEmpty) {
            println("No tasks found.")
          } else {
            println(s"\n--- All Tasks (${tasks.length}) ---")
            tasks.foreach(x=>println("  " + FileStorage.eventToString(x).trim))
            println()
          }
          
        case "complete"=>
          val tasks = service.listTasks()
          if (tasks.isEmpty) {
            println("No tasks to complete.")
          } else {
            println("\n--- Tasks ---")
            tasks.zipWithIndex.foreach { case (x, i) => 
              println(s"  ${i+1}. " + FileStorage.eventToString(x).trim)
            }
            print("\nSelect task number to complete: ")
            val input = StdIn.readLine()
            try {
              val num = input.toInt
              if (num > 0 && num <= tasks.length) {
                val taskEvent = tasks(num - 1)
                taskEvent match {
                  case TaskCreated(task) =>
                    service.completeTask(task.id)
                    println(s"✓ Task completed: ${task.title}")
                  case _ =>
                    println("✗ Cannot complete this event")
                }
              } else {
                println("✗ Invalid task number")
              }
            } catch {
              case _: NumberFormatException => println("✗ Please enter a number")
            }
          }
          
        case "pending"=>
          val pending = service.listPending()
          if (pending.isEmpty) {
            println("No pending tasks!")
          } else {
            println(s"\n--- Pending Tasks (${pending.length}) ---")
            pending.foreach(x=>println("  " + FileStorage.eventToString(x).trim))
            println()
          }
          
        case "quit" | "exit"=>
          quit=true
          println("\nGoodbye!")
          
        case "" =>
          
        case unknown =>
          println(s"✗ Unknown command: '$unknown'")
          println("  Try: add, list, complete, pending, quit")
      }
    }
  }
}
