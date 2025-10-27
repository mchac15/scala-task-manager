error id: 046B01E7E3DF6E9E826DC8A89D81964C
file://<WORKSPACE>/Service.scala
### java.lang.IndexOutOfBoundsException: 0

occurred in the presentation compiler.



action parameters:
offset: 795
uri: file://<WORKSPACE>/Service.scala
text:
```scala
class TaskService(filename:String, var id:Int=0){
  def loadManager():TaskManager=
    TaskManager(FileStorage.loadEvents(filename))
  def saveManager(manager:TaskManager):Unit=
    FileStorage.saveEvents(manager.events,filename)
  def addTask(title:String):TaskManager=
    val current=loadManager().addTask(TaskCreated(Task(id++,title, false,Time.now())))
    saveManager(current.addTask(task))
    current
  def completeTask(id:String):TaskManager=
    val current=loadManager().addTask(TaskCompleted(id))
    saveManager(current)
    current
  def listTasks()=
    loadManager().events
  def listPending()=
    listTasks().filter(
      x=>
        x match 
        case TaskCompleted(id) => 
          false
        case TaskUncompleted(id) => 
          false
        case TaskCreated(task@@)
      )
}
// TODO: Create a class TaskService(filename: String) with:
//
// def loadManager(): TaskManager = {
//   // Load events from file using FileStorage
//   // Create TaskManager with those events
// }
//
// def saveManager(manager: TaskManager): Unit = {
//   // Save manager's events to file using FileStorage
// }
//
// def addTask(title: String): TaskManager = {
//   // Load current manager
//   // Create new task with UUID
//   // Add to manager
//   // Save manager
//   // Return updated manager
// }
//
// def completeTask(id: String): TaskManager = {
//   // Load, update, save, return
// }
//
// def listTasks(): List[Task] = {
//   // Load and return all tasks
// }
//
// def listPending(): List[Task] = {
//   // Load and filter for !completed
// }

```


presentation compiler configuration:
Scala version: 3.7.3-bin-nonbootstrapped
Classpath:
<WORKSPACE>/.scala-build/scala_d5c0a6989e/classes/main [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala3-library_3/3.7.3/scala3-library_3-3.7.3.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala-library/2.13.16/scala-library-2.13.16.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/com/sourcegraph/semanticdb-javac/0.10.0/semanticdb-javac-0.10.0.jar [exists ], <WORKSPACE>/.scala-build/scala_d5c0a6989e/classes/main/META-INF/best-effort [missing ]
Options:
-Xsemanticdb -sourceroot <WORKSPACE> -Ywith-best-effort-tasty




#### Error stacktrace:

```
scala.collection.LinearSeqOps.apply(LinearSeq.scala:131)
	scala.collection.LinearSeqOps.apply$(LinearSeq.scala:128)
	scala.collection.immutable.List.apply(List.scala:79)
	dotty.tools.pc.InferCompletionType$.inferType(InferExpectedType.scala:94)
	dotty.tools.pc.InferCompletionType$.inferType(InferExpectedType.scala:62)
	dotty.tools.pc.completions.Completions.advancedCompletions(Completions.scala:523)
	dotty.tools.pc.completions.Completions.completions(Completions.scala:122)
	dotty.tools.pc.completions.CompletionProvider.completions(CompletionProvider.scala:139)
	dotty.tools.pc.ScalaPresentationCompiler.complete$$anonfun$1(ScalaPresentationCompiler.scala:197)
```
#### Short summary: 

java.lang.IndexOutOfBoundsException: 0