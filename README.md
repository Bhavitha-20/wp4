# Employee Management System

A menu-based Java console application.

## Files
- `src/Employee.java` — Employee data model
- `src/EmployeeFileHandler.java` — Handles saving/loading employee records to/from `employees.txt`
- `src/EmployeeManagementSystem.java` — Main class with the menu-driven logic

## How to compile and run

```
cd src
javac *.java
java EmployeeManagementSystem
```

Running the program creates/updates `employees.txt` in the directory you run it from
(each `Add an Employee` call appends one record).

## Menu

```
Main Menu
1. Add an Employee
2. Display All
3. Exit
```

- **1** — Prompts for Employee ID, Name, Age, and Salary, then saves the record to the file.
- **2** — Prints all saved employee records between `----Report-----` and `----End of Report-----`.
- **3** — Prints `Exiting the System` and closes the program.

## Sample interaction

```
Main Menu
1. Add an Employee
2. Display All
3. Exit
1
Enter Employee ID: 120
Enter Employee Name: Sudhir
Enter Employee Age: 33
Enter Employee Salary: 90000
Main Menu
1. Add an Employee
2. Display All
3. Exit
1
Enter Employee ID: 130
Enter Employee Name: Selvan
Enter Employee Age: 40
Enter Employee Salary: 100000
Main Menu
1. Add an Employee
2. Display All
3. Exit
2
----Report-----
120 Sudhir 33 90000.0
130 Selvan 40 100000.0
----End of Report-----
Main Menu
1. Add an Employee
2. Display All
3. Exit
3
Exiting the System
```
