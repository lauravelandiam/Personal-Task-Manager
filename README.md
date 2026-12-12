# Personal Task Manager

A simple console application written in Java to organize personal tasks.
Developed as the OOP project for the Advanced Programming at Gisma University.

**Author:** Laura Sophia Velandia M (GH1046514)

## Features

- Add tasks (with or without a due date)
- Remove tasks
- Mark tasks as completed
- Show pending tasks
- Show all tasks
- Save tasks to a file (`tasks.txt`) and load them automatically on start

## Concepts used

- Classes, objects and constructors
- Encapsulation 
- Inheritance 
- Polymorphism 
- Abstract class and interface 
- Method and constructor overloading
- Collections 
- File I/O (`BufferedReader` and `BufferedWriter`)
- Exception handling (custom `TaskNotFoundException`)
- Multithreading (`AutoSaver` with `Runnable` and `Thread`)

## Project structure

```
src/taskmanager/
    Main.java
    TaskManager.java
    Task.java
    SimpleTask.java
    DeadlineTask.java
    Saveable.java
    AutoSaver.java
    TaskNotFoundException.java
```

## How to run

1. Download or clone this repository.
 