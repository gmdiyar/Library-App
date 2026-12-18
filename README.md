# Community Library & Media Management System

COMP 2247 Final Exam Project. A JavaFX app for a library's items and its patrons.

# Showcase

https://www.youtube.com/watch?v=XSewt2SLdjo

## Download

Get **Library_App_Final.zip** from the [latest release](https://github.com/gmdiyar/Library-App/releases/tag/Release) and unzip it. Inside:

- `Library_App.jar`: the jar, ready to run.
- `Library_App.bat`: Windows launcher that also shows the console (**to be used for showing full output**).
- `catalog.csv`: the starting catalog, keep it next to the jar.
- `Library_App/`: the full source code as a Maven project.

## Run it

Needs Java 17 or newer, nothing else.

- **Windows:** double-click `Library_App.bat` or `Library_App.jar` if you don't want a console.
- **Mac/Linux:** open a terminal in the unzipped folder and run `java -jar Library_App.jar`.

## For grading

Several buttons print to the console, not the window: Print Reports, Follow-Up Report, Print BST In-Order, and the checkout and return messages. Double-clicking the jar hides the console, so use the `.bat` or a terminal. The `WARNING` lines at the top come from JavaFX and can be ignored.

To run the full Parts A–J console demo:

```
java -cp Library_App.jar project.library_app.Capstone_Giyash
```

## Source

Open `Library_App/` as a Maven project (JDK 24 or newer) and run `Capstone_Giyash`. The reflection is at the top of `Capstone_Giyash.java`.
