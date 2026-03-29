# Student Registration System (Pure Java, JSP, & Servlet)

A core curriculum web application built using foundational Java technologies.

## Technology Stack
- **Backend:** Java JDK 17
- **Web Layer:** Jakarta EE (Servlets & JSP)
- **Database:** MySQL (accessed via Raw JDBC)
- **Server:** Apache Tomcat (v9 or v10)
- **Design Patterns:** MVC (Model-View-Controller) and DAO (Data Access Object)

## Project Structure
```text
Student-Registration-System/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/student/registration/
│       │       ├── controller/ (Servlets)
│       │       ├── dao/        (JDBC Logic)
│       │       ├── model/      (POJOs)
│       │       └── util/       (DB connection manager)
│       └── webapp/
│           ├── WEB-INF/
│           │   ├── jsp/        (Protected JSPS)
│           │   └── web.xml     (Servlet Mapping)
│           └── index.jsp       (Home / Registration Form)
├── sql/
│   └── schema.sql              (Database script)
└── README.md
```

## Setup Instructions

### 1. Database Configuration
1. Install **MySQL Server** and create a database named `student_db`.
2. Execute the `sql/schema.sql` script to create the `students` table.
3. Update the credentials in `src/main/java/com/student/registration/util/DBConnectionManager.java` (username and password) to match your local setup.

### 2. Dependencies
To run this project, you need the following manually added JARs in your Tomcat `lib/` directory or bundled with the WAR:
1. **MySQL Connector/J:** Download the latest MySQL JDBC driver (`mysql-connector-java-x.x.x.jar`) and place it inside the `web/WEB-INF/lib` folder of your project or in Tomcat's `lib` directory.
2. **JSTL (Jakarta Standard Tag Library):** Since we use JSTL tags (`<c:forEach>`, etc.), ensure `jakarta.servlet.jsp.jstl-api.jar` and `jakarta.servlet.jsp.jstl.jar` are included in the classpath.

### 3. Deployment to Tomcat
1. Compile the Java source files into classes.
2. Package the application as a `.war` file (e.g., `StudentReg.war`).
3. Deploy to Tomcat:
   - Copy the `.war` file to the `webapps` folder of your Apache Tomcat installation.
   - Start Tomcat (`bin/startup.sh` or `bin/startup.bat`).
4. Access the application at: `http://localhost:8080/StudentReg/`

## Core Requirements Accomplished
- [x] Pure Java / Raw JDBC (no ORMs).
- [x] Manual doGet/doPost handling in Servlets.
- [x] MVC and DAO architecture.
- [x] Singleton Database connection manager.
- [x] Form processing and dynamic student list display.
