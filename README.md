# Employee Management System (Java OOP Project)

A simple and complete Employee Management System built using Core Java.  
This project demonstrates important OOP concepts such as Abstraction, Inheritance, Polymorphism, Interfaces, and File Handling with Serialization.

---

##  Features

- Add Manager  
- Add Developer  
- Calculate Salary Automatically  
- Search Employee by ID  
- Display All Employees  
- Update Employee Salary  
- Delete Employee  
- Assign Projects  
- File Handling (Save & Load using Serialization)  
- Custom Exception Handling  
- Menu-Driven Console Application  

---

##  OOP Concepts Used

###  Abstraction  
Abstract class `Employee` with abstract methods.

###  Inheritance  
`Manager` and `Developer` classes extend `Employee`.

###  Polymorphism  
Method overriding: `calculateSalary()`, `getRole()`, `toString()`.

###  Encapsulation  
Private variables with getter methods.

###  Interface  
`Work` interface implemented by Manager & Developer.

###  Custom Exceptions  
`EmployeeNotFoundException` used for error handling.

---

##  Project Structure

```
EmployeeManagementSystem/src
│
├── Employee.java
├── Manager.java
├── Developer.java
├── Project.java
├── FileHandler.java
├── EmployeeNotFoundException.java
└── Main.java
```

---

##  How to Run

1. Download or clone the repository  
2. Open the project in any Java IDE (IntelliJ, Eclipse, VS Code, NetBeans)  
3. Run the `Main.java` file  
4. Use the menu options to manage employees  

---

##  File Handling

All employee data is stored in a file named:

```
employees.dat
```

This file is automatically created when the program runs.

---

##  Author

**Jeevan Singh Rajput**  
Java Developer | OOP | Spring Boot Learner

---

 *If you like this project, please give it a star!*
