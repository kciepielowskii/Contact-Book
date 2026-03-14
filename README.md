# Contact Book Application (Java)

## 📌 Project Overview
A robust Command Line Interface (CLI) application designed to demonstrate the core principles of **Object-Oriented Programming (OOP)** in Java. The project focuses on efficient data management using the Java Collections Framework and follows a modular architectural pattern.

## 🛠 Technical Stack & Concepts
* **Language:** Java (JDK 17+)
* **Data Structures:** `ArrayList` for dynamic data storage.
* **OOP Principles:** * **Encapsulation:** Implementation of private fields with public getters.
    * **Abstraction:** Separation of business logic from the user interface.
    * **Modularity:** Divided into data models, service managers, and entry points.
* **Logic Flow:** Implementation of Case-Insensitive search algorithms and CRUD (Create, Read, Delete) operations.

## ⚙️ Features
* **Dynamic Management:** Add, list, and delete entries in real-time.
* **Search Engine:** Efficient lookup by lastName attribute using string normalization.
* **Input Validation:** Streamlined handling of user input via the `Scanner` class.
* **Clean UI:** Formatted console output for enhanced readability.

## 📂 Project Structure
* `Contact.java`: Data model (POJO - Plain Old Java Object).
* `ContactManager.java`: Service layer handling the business logic and collection management.
* `Main.java`: Controller/UI layer managing the application lifecycle.

## 🚀 Execution
1. Compile all source files:
   ```bash
   javac *.java
