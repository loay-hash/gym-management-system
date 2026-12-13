# Gym Management System

A console-based Gym Management System developed in Java using Object-Oriented Programming (OOP) principles.

This project was created as part of my Java coursework to demonstrate practical applications of OOP concepts through a simple gym membership management system.

## Features

- Register new gym members.
- Support multiple membership types:
  - Basic Membership
  - Premium Membership
  - Student Membership
- Automatically generate unique member IDs.
- Search for members by ID or name.
- Display all registered members.
- Generate financial reports.
- Validate user input.
- Display additional student membership details.

## Object-Oriented Programming Concepts

This project demonstrates the following Java concepts:

- **Encapsulation:** Private fields with getters and setters.
- **Inheritance:** BasicMember, PremiumMember, and StudentMember extend the abstract Member class.
- **Abstraction:** The abstract Member class defines common member behavior.
- **Polymorphism:** Parent-class references are used to handle different member types.
- **Method Overriding:** Subclasses provide their own implementations of inherited methods.
- **Method Overloading:** Members can be searched using either an ID or a name.
- **Interfaces:** The Billable interface defines a common billing contract.
- **Static Members:** A static counter automatically generates unique member IDs.
- **Type Casting and instanceof:** Used to access student-specific functionality.

## Project Structure

GymManagementSystem/
│
├── Member.java
├── BasicMember.java
├── PremiumMember.java
├── StudentMember.java
├── Billable.java
├── ProteinShake.java
├── Gym.java
├── Main.java
│
└── ClassDiagram.pdf


## Membership Plans

| Membership Type | Monthly Fee |
| Basic | 1,000 EGP |
| Premium | 2,000 EGP |
| Student | 700 EGP |

## Technologies Used

- Java
- Object-Oriented Programming
- Java Standard Library

## How to Run

1. Make sure Java JDK is installed.
2. Clone or download this repository.
3. Open the project folder in your preferred Java IDE or terminal.
4. Compile the Java source files:


javac *.java

5. Run the application:

java Main

## Class Diagram

The `ClassDiagram.pdf` file contains the UML class diagram illustrating the system's classes and their relationships, including inheritance, interface implementation, and associations.

-----------------------------------------------------------------------------------

**Author:** [loay-hash](https://github.com/loay-hash)

*Created as a Java Object-Oriented Programming coursework project.*
