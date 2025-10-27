# Task Manager - Event Sourcing in Scala

A command-line task management application demonstrating **event sourcing** architecture in Scala.

## 🎯 Overview

This project stores all task changes as immutable events rather than current state. The current state is reconstructed by replaying these events - providing a complete audit trail and enabling features like time travel debugging.

## ✨ Features

- Add, complete, and list tasks
- Event sourcing with full history
- File-based persistence
- Interactive CLI interface
- Functional programming patterns

## 🏗️ Architecture

### Event Flow
```
User Action → Event Created → Event Stored → State Reconstructed
```

### Core Components

**Events:**
```scala
sealed trait TaskEvent
case class TaskCreated(task: Task) extends TaskEvent
case class TaskCompleted(id: String) extends TaskEvent
case class TaskUncompleted(id: String) extends TaskEvent
```

**State Reconstruction:**
```scala
def allTasks: List[Task] = {
  events.foldLeft[List[Task]](Nil)((tasks, event) => 
    // Replay events to rebuild current state
  )
}
```

## 📁 Project Structure

```
task-manager/
├── build.sbt              # Build configuration
├── src/main/scala/
│   ├── Model.scala        # Events & event sourcing logic
│   ├── FileStorage.scala  # Persistence layer
│   ├── Service.scala      # Business logic
│   └── App.scala          # CLI interface
└── README.md
```

## 🚀 Installation

**Prerequisites:** Scala 2.13.x, SBT, Java 8+

```bash
# Clone and run
git clone https://github.com/yourusername/task-manager-scala.git
cd task-manager-scala
sbt run
```

## 💻 Usage

```bash
sbt run
```

### Commands

| Command    | Description                    |
|------------|--------------------------------|
| `add`      | Add a new task                 |
| `list`     | Show all tasks                 |
| `complete` | Mark a task as complete        |
| `pending`  | Show pending tasks             |
| `quit`     | Exit                           |

### Example Session

```
> add
Enter title: Learn Scala
✓ Task added: Learn Scala

> list
--- All Tasks (1) ---
  0|Learn Scala|false|1730044800000

> complete
Select task number: 1
✓ Task completed: Learn Scala

> quit
Goodbye!
```

## 🔧 Technical Implementation

### Key Scala Concepts

- **Case Classes** - Immutable data models
- **Sealed Traits** - Type-safe event hierarchy
- **Pattern Matching** - Event handling
- **Collections** - `foldLeft`, `filter`, `map`
- **Immutability** - Functional programming principles

### Event Sourcing Benefits

1. **Full Audit Trail** - Complete history of changes
2. **Time Travel** - Reconstruct state at any point
3. **Debugging** - Replay events to find bugs
4. **Data Integrity** - Append-only, immutable events

## 📖 Example Event Log

```
0|Learn Scala|false|1730044800000
1|Write code|false|1730044900000
0|Completed
```

Replaying these events produces:
- ✅ Learn Scala (completed)
- ⏳ Write code (pending)

## 🔮 Future Improvements

- Task deletion and editing
- Categories and tags
- Due dates
- Undo/redo functionality
- Web UI
- Database backend
- Unit tests
## 👤 Author

**Mathéo Chacón**  
EPFL MSc Computer Science Student  
GitHub: [@mchac15](https://github.com/mchac15)


**Built as a learning project to understand event sourcing and functional programming in Scala.**
