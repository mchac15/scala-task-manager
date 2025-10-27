error id: file://<WORKSPACE>/FileStorage.scala:java/io/PrintWriter#
file://<WORKSPACE>/FileStorage.scala
empty definition using pc, found symbol in pc: java/io/PrintWriter#
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -java/io/PrintWriter#
	 -PrintWriter#
	 -scala/Predef.PrintWriter#
offset: 158
uri: file://<WORKSPACE>/FileStorage.scala
text:
```scala
import scala.io.Source
import java.io.PrintWriter
object FileStorage{
  def saveEvents(events:List[TaskEvent], filename:String):Unit=
    val printWriter=new @@PrintWriter()

}

// TODO: Create an object FileStorage with these methods:
//
// def saveEvents(events: List[TaskEvent], filename: String): Unit = {
//   // Open a PrintWriter
//   // For each event, convert it to a string line
//   // Write to file
//   // Close writer
// }
//
// def loadEvents(filename: String): List[TaskEvent] = {
//   // Check if file exists, if not return empty list
//   // Read all lines from file
//   // Convert each line back to TaskEvent
//   // Return list of events
// }
//
// Helper methods you'll need:
// def eventToString(event: TaskEvent): String = ???
//   // Pattern match and convert to "CREATE|id|title|completed|timestamp"
//   // or "COMPLETE|id" or "UNCOMPLETE|id"
//
// def stringToEvent(line: String): Option[TaskEvent] = ???
//   // Split by "|"
//   // Pattern match on first element
//   // Parse and create appropriate event

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/io/PrintWriter#