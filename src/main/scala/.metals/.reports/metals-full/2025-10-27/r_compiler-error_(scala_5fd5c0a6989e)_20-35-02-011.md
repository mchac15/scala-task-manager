error id: D6C16B3B00ADD7EC47750885DA715699
file://<WORKSPACE>/FileStorage.scala
### java.lang.AssertionError: assertion failed: position error, parent span does not contain child span
parent      = new BufferedReader(new FileReader(filename) reader _root_.scala.Predef.???) # -1,
parent span = <471..637>,
child       = new FileReader(filename) reader _root_.scala.Predef.??? # -1,
child span  = [490..523..642]

occurred in the presentation compiler.



action parameters:
uri: file://<WORKSPACE>/FileStorage.scala
text:
```scala
import scala.io.Source
import java.io.PrintWriter
import java.io.FileReader
import scala.util.Try
import scala.util.control.Exception.Catch
object FileStorage{
  def saveEvents(events:List[TaskEvent], filename:String):Unit=
    val printWriter=new PrintWriter(filename)
    events.foreach(
      (xs:TaskEvent)=>
        printWriter.write(eventToString(xs))
      )
    printWriter.close()

  def loadEvents(filename:String):List[TaskEvent]= 
    Try{
        val reader=new BufferedReader(new FileReader(filename)
        reader match
          case null=> 
            Nil
          case x=>
            val line:String=reader.readLine
    }Catch{
      Nil
    }
    

  def eventToString(event:TaskEvent):String=
    event match
      case TaskCreated(task:Task)=>
          task.id+"|"+task.title+"|"+task.completed+"|"+task.createdAt+"\n"
      case TaskCompleted(id:String)=>
          id+"|Completed"+"\n"
      case TaskUncompleted(id:String)=>
          id+"|UnCompleted"+"\n"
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


presentation compiler configuration:
Scala version: 3.7.3-bin-nonbootstrapped
Classpath:
<WORKSPACE>/.scala-build/scala_d5c0a6989e/classes/main [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala3-library_3/3.7.3/scala3-library_3-3.7.3.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala-library/2.13.16/scala-library-2.13.16.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/com/sourcegraph/semanticdb-javac/0.10.0/semanticdb-javac-0.10.0.jar [exists ], <WORKSPACE>/.scala-build/scala_d5c0a6989e/classes/main/META-INF/best-effort [missing ]
Options:
-Xsemanticdb -sourceroot <WORKSPACE> -Ywith-best-effort-tasty




#### Error stacktrace:

```
scala.runtime.Scala3RunTime$.assertFailed(Scala3RunTime.scala:8)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:186)
	dotty.tools.dotc.ast.Positioned.check$1$$anonfun$3(Positioned.scala:216)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:15)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:10)
	scala.collection.immutable.List.foreach(List.scala:334)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:216)
	dotty.tools.dotc.ast.Positioned.checkPos(Positioned.scala:237)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:211)
	dotty.tools.dotc.ast.Positioned.checkPos(Positioned.scala:237)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:211)
	dotty.tools.dotc.ast.Positioned.check$1$$anonfun$3(Positioned.scala:216)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:15)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:10)
	scala.collection.immutable.List.foreach(List.scala:334)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:216)
	dotty.tools.dotc.ast.Positioned.checkPos(Positioned.scala:237)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:211)
	dotty.tools.dotc.ast.Positioned.check$1$$anonfun$3(Positioned.scala:216)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:15)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:10)
	scala.collection.immutable.List.foreach(List.scala:334)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:216)
	dotty.tools.dotc.ast.Positioned.checkPos(Positioned.scala:237)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:211)
	dotty.tools.dotc.ast.Positioned.checkPos(Positioned.scala:237)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:211)
	dotty.tools.dotc.ast.Positioned.checkPos(Positioned.scala:237)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:211)
	dotty.tools.dotc.ast.Positioned.check$1$$anonfun$3(Positioned.scala:216)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:15)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:10)
	scala.collection.immutable.List.foreach(List.scala:334)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:216)
	dotty.tools.dotc.ast.Positioned.checkPos(Positioned.scala:237)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:211)
	dotty.tools.dotc.ast.Positioned.checkPos(Positioned.scala:237)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:211)
	dotty.tools.dotc.ast.Positioned.check$1$$anonfun$3(Positioned.scala:216)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:15)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:10)
	scala.collection.immutable.List.foreach(List.scala:334)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:216)
	dotty.tools.dotc.ast.Positioned.checkPos(Positioned.scala:237)
	dotty.tools.dotc.parsing.Parser.parse$$anonfun$1(ParserPhase.scala:39)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:15)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:10)
	dotty.tools.dotc.core.Phases$Phase.monitor(Phases.scala:510)
	dotty.tools.dotc.parsing.Parser.parse(ParserPhase.scala:40)
	dotty.tools.dotc.parsing.Parser.$anonfun$2(ParserPhase.scala:52)
	scala.collection.Iterator$$anon$6.hasNext(Iterator.scala:479)
	scala.collection.Iterator$$anon$9.hasNext(Iterator.scala:583)
	scala.collection.immutable.List.prependedAll(List.scala:152)
	scala.collection.immutable.List$.from(List.scala:685)
	scala.collection.immutable.List$.from(List.scala:682)
	scala.collection.IterableOps$WithFilter.map(Iterable.scala:900)
	dotty.tools.dotc.parsing.Parser.runOn(ParserPhase.scala:51)
	dotty.tools.dotc.Run.runPhases$1$$anonfun$1(Run.scala:380)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:15)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:10)
	scala.collection.ArrayOps$.foreach$extension(ArrayOps.scala:1324)
	dotty.tools.dotc.Run.runPhases$1(Run.scala:373)
	dotty.tools.dotc.Run.compileUnits$$anonfun$1$$anonfun$2(Run.scala:420)
	dotty.tools.dotc.Run.compileUnits$$anonfun$1$$anonfun$adapted$1(Run.scala:420)
	scala.Function0.apply$mcV$sp(Function0.scala:42)
	dotty.tools.dotc.Run.showProgress(Run.scala:482)
	dotty.tools.dotc.Run.compileUnits$$anonfun$1(Run.scala:420)
	dotty.tools.dotc.Run.compileUnits$$anonfun$adapted$1(Run.scala:432)
	dotty.tools.dotc.util.Stats$.maybeMonitored(Stats.scala:69)
	dotty.tools.dotc.Run.compileUnits(Run.scala:432)
	dotty.tools.dotc.Run.compileSources(Run.scala:319)
	dotty.tools.dotc.interactive.InteractiveDriver.run(InteractiveDriver.scala:161)
	dotty.tools.pc.CachingDriver.run(CachingDriver.scala:45)
	dotty.tools.pc.WithCompilationUnit.<init>(WithCompilationUnit.scala:31)
	dotty.tools.pc.SimpleCollector.<init>(PcCollector.scala:357)
	dotty.tools.pc.PcSemanticTokensProvider$Collector$.<init>(PcSemanticTokensProvider.scala:63)
	dotty.tools.pc.PcSemanticTokensProvider.Collector$lzyINIT1(PcSemanticTokensProvider.scala:63)
	dotty.tools.pc.PcSemanticTokensProvider.Collector(PcSemanticTokensProvider.scala:63)
	dotty.tools.pc.PcSemanticTokensProvider.provide(PcSemanticTokensProvider.scala:88)
	dotty.tools.pc.ScalaPresentationCompiler.semanticTokens$$anonfun$1(ScalaPresentationCompiler.scala:158)
```
#### Short summary: 

java.lang.AssertionError: assertion failed: position error, parent span does not contain child span
parent      = new BufferedReader(new FileReader(filename) reader _root_.scala.Predef.???) # -1,
parent span = <471..637>,
child       = new FileReader(filename) reader _root_.scala.Predef.??? # -1,
child span  = [490..523..642]