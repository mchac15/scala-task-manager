error id: 046B01E7E3DF6E9E826DC8A89D81964C
file://<WORKSPACE>/Model.scala
### java.lang.IndexOutOfBoundsException: 0

occurred in the presentation compiler.



action parameters:
offset: 652
uri: file://<WORKSPACE>/Model.scala
text:
```scala
import java.util.Optional

case class Task(id:String, title:String, completed:Boolean, createdAt:Optional[Long])

sealed trait TaskEvent

case class TaskCreated(task:Task) extends TaskEvent
case class TaskCompleted(id:String) extends TaskEvent
case class TaskUncompleted(id:String) extends TaskEvent

case class TaskManager(events:List[TaskEvent]){

  def allTasks:List[Task]=
    events.foldLeft[List[Task]](Nil)(
      (x,xs)=> 
        xs match
        case TaskCreated(task:Task)=>
          x.appended(task)
        case TaskCompleted(id:String)=>
          x.foldLeft(Nil)((xP, xsP=>
              xsP match 
                case TaskCreated(task@@)
         ))
        case TaskUncompleted(id:String)=>
          x
      )

  def addTask(task:Task):TaskManager=
    val newTask=TaskCreated(task)
    TaskManager(newTask::events)

  def completeTask(id:String):TaskManager=
    val newTasks:List[TaskEvent]=events.filter(
      _ match
        case TaskCreated(task:Task)=>
          task.id!=id
        case TaskCompleted(id:String)=>
          true
        case TaskUncompleted(id:String)=>
          true
    )
    TaskManager(TaskCompleted(id)::newTasks)
}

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