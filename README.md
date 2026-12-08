LibraSphere – Library Management System

LibraSphere is a **Core Java-based Library Management System** developed to simplify and manage basic library operations. It uses JDBC to connect Java applications with a MySQL database.

##  Project Overview

The main objective of this project is to manage library book records efficiently through a Java application.

##  Technologies Used

- **Programming Language:** Java
- **Database:** MySQL
- **Database Connectivity:** JDBC
- **IDE:** Eclipse
- **Version Control:** Git & GitHub

##  Features

- Add and manage book records.
- Retrieve book information.
- Update book details.
- Delete book records.
- Store and manage book information using MySQL.
- Connect Java with MySQL using JDBC.

##  Project Structure

```text
LibraryManagementSystem/
│
├── src/
│   └── com/
│       └── LMS/
│           └── Project/
│               ├── Book.java
│               ├── BookDAO.java
│               ├── DBConnection.java
│               └── Main.java
│
├── .classpath
├── .project
├── .gitignore
└── README.md
```

##  Requirements

Before running this project, make sure you have installed:

1. Java Development Kit (JDK)
2. Eclipse IDE
3. MySQL Server
4. MySQL Connector/J

##  How to Run the Project

1. Clone the repository:

   ```bash
   git clone https://github.com/jvamsikrishna9100-droid/LibraSphere.git
   ```

2. Open Eclipse IDE.

3. Import the project into Eclipse.

4. Configure the MySQL database connection in `DBConnection.java`.

5. Make sure the required MySQL database and tables are created.

6. Add MySQL Connector/J to the project's build path.

7. Run `Main.java`.

##  Database Connectivity

This project uses JDBC to establish a connection between Java and MySQL.

The `DBConnection.java` class handles database connectivity, while `BookDAO.java` handles database operations related to book records.

##  Future Enhancements

- Add a user login system.
- Implement book issue and return functionality.
- Add student/member management.
- Develop a graphical user interface.
- Generate library reports.

##  Developer

**Vamsi Krishna**

Java Developer | MCA Graduate

##  GitHub Repository

[LibraSphere – Library Management System](https://github.com/jvamsikrishna9100-droid/LibraSphere)

---
