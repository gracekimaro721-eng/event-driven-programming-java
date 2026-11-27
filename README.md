# Event-Driven Programming — Java Coursework

A complete collection of practical activities for the Event-Driven Programming
unit, organized week by week. The work moves from the event-driven model and
classic design patterns (Observer) through Swing event handling and advanced
Swing components, into JavaFX (FXML, events, properties/binding, concurrency),
and finishes with a database-backed JavaFX capstone application.

## Learning objectives

- Contrast the procedural and event-driven programming models.
- Apply the Observer pattern with custom interfaces and Java's legacy
  `Observable`/`Observer` API, and compare it with property-change listeners.
- Build desktop GUIs with Swing and handle action, item, document, mouse and
  keyboard events.
- Use advanced Swing components: `JList` renderers, `JTable`, `JTree`, tabs,
  menus and dialogs.
- Build JavaFX applications with layouts, FXML/Scene Builder and controllers.
- Understand JavaFX event propagation, custom events and drag-and-drop.
- Use JavaFX properties and binding (unidirectional, bidirectional, listeners).
- Run background work with `Task` and `Service` without freezing the UI.
- Integrate a JavaFX front end with MySQL through JDBC, using background
  database tasks and a scheduled heartbeat.

## Repository structure

```
event-driven-programming-java/
├── week01-edp/                     Procedural vs event-driven calculators
├── week02-observer-pattern/        Observer pattern activities + comparison
├── week03-swing-gui/               First Swing window (NetBeans Ant project)
├── week04-event-handling/          Swing event-handling activities
├── week05-advanced-swing/          JList, JTable, JTree, menus/dialogs, capstone
├── week06-javafx/                  JavaFX windows, layouts, FXML, controllers
├── week07-javafx-events/           Event propagation, mouse/key, custom events
├── week08-javafx-bindings/         Properties and binding demos
├── week09-async-javafx/            Task, Service, progress and freeze demos
└── week10-university-system/       MySQL-backed JavaFX capstone (Maven)
```

### Week 1 — Event-Driven Programming

`week01-edp/procedural/ProceduralCalculator.java` solves a calculation with a
straight-line procedural flow, while `week01-edp/eventdriven/EventDrivenCalculator.java`
reacts to user actions through listeners. The pair illustrates the shift from
"program controls the flow" to "events control the flow".

### Week 2 — Observer Pattern

- `activity1-weather-station` — classic Subject/Observer weather station with
  multiple displays.
- `activity2-legacy-observer` — the same idea using the deprecated
  `java.util.Observable` / `Observer` API.
- `activity3-custom-observer` — a refactored custom observer contract and a
  tightly coupled comparison.
- `activity4-comparison` — `PropertyChangeListener` demo and a written
  comparison (`Comparison.md`).

### Week 3 — Swing GUI

A NetBeans Ant project (`week03-swing-gui/first-swing-app`) containing the
first Swing window and its `.form` design file. Open the project in NetBeans
and run it normally.

### Week 4 — Event Handling

`activity1-actionlistener-basics` through `activity5-interactive-form` cover
anonymous, named and lambda listeners, item/document listeners, a counter
application and an interactive registration form.
`activity7-mouse-and-key` demonstrates mouse and keyboard events.

### Week 5 — Advanced Swing

JList with a custom renderer, JTable models, JTree with tabs, menus and
dialogs, and a file-manager capstone (`activity5-capstone-file-manager`).

### Week 6 — JavaFX Fundamentals

Maven project with window/layout demos, an FXML application, a login
controller and a dashboard (`com.example.App` is the default entry point).

### Week 7 — JavaFX Events

Event propagation/bubbling, mouse and key handling, custom events, a login
success event and drag-and-drop. The default entry point is
`com.example.EventPropagationDemo`; other demos in the same package can be run
by changing `javafx.mainClass` or from the IDE.

### Week 8 — JavaFX Properties and Binding

Unidirectional and bidirectional binding, invalidation/change listeners, and a
reactive form (`com.example.ReactiveFormApp`).

### Week 9 — Asynchronous JavaFX

`Task` and `Service` examples, progress reporting, and a UI-freeze demo that
shows why long-running work must stay off the JavaFX Application Thread.

### Week 10 — University Management System (Capstone)

A JavaFX + FXML application backed by MySQL:

- `programs` and `students` tables (`DatabaseUtil.initializeDatabase()`),
- student list loaded on a background `Task`,
- student registration inserted off the UI thread,
- a scheduled heartbeat that prints every five seconds.

## Requirements

- JDK 17 or newer
- Maven 3.9+ for the Maven weeks (6–10)
- NetBeans (optional) for the Week 3 Ant project
- MySQL 8 for Week 10 only

## Running the projects

### Maven weeks (6–10)

```bash
cd week10-university-system
mvn javafx:run
```

### Week 3 (NetBeans Ant project)

Open `week03-swing-gui/first-swing-app` in NetBeans and run it, or compile the
source directly:

```bash
javac -d out week03-swing-gui/first-swing-app/src/firstswingapp/*.java
```

### Plain Java weeks (1, 2, 4, 5)

Each activity folder is self-contained:

```bash
cd week04-event-handling/activity4-counter-app
javac *.java
java CounterApp
```

## Week 10 database setup

The capstone uses MySQL and never stores credentials in the repository.
Connection settings can be overridden with environment variables:

| Variable | Default |
| --- | --- |
| `UNIVERSITY_DB_URL` | `jdbc:mysql://localhost:3306/university_db` |
| `UNIVERSITY_DB_USER` | `root` |
| `UNIVERSITY_DB_PASSWORD` | placeholder value in `DatabaseUtil` |

Create the schema and seed data by calling `DatabaseUtil.initializeDatabase()`
(or run the equivalent `CREATE TABLE` statements manually). Set your local
password through `UNIVERSITY_DB_PASSWORD` before launching; do not commit it.

> Note: `App` does not call `initializeDatabase()` automatically. On a fresh
> database, initialize the schema once before starting the application.

## Repository hygiene

Compiled classes, Maven `target/` folders, IDE metadata, logs, local database
files and environment files are ignored via `.gitignore`. Real passwords must
never be committed; use environment variables or a local, ignored file.

## Author

Grace Kimaro — Event-Driven Programming coursework.
