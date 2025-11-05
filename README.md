# ServletsJspApp

Simple Java web application demonstrating:
- User Login (Servlet + HTML form)
- Employee records display and search (Servlet + JDBC)
- Student Attendance portal (JSP + Servlet + JDBC)

## Structure

```
ServletsJspApp/
 ├── pom.xml
 ├── .gitignore
 ├── README.md
 ├── sql/
 │    └── setup.sql
 └── src/
      ├── main/java/com/example/
      │    ├── LoginServlet.java
      │    ├── EmployeeServlet.java
      │    └── AttendanceServlet.java
      ├── main/resources/
      │    └── db.properties
      └── main/webapp/
           ├── login.html
           ├── employee.html
           ├── attendance.jsp
           └── WEB-INF/
                └── web.xml
```

## Prerequisites
- JDK 8+
- Maven
- Apache Tomcat 9/10
- MySQL 8.x

## Setup

1. Import into VS Code or any IDE supporting Maven.
2. Create databases and tables:
   Run `sql/setup.sql` in your MySQL client.
3. Update DB credentials if needed in:
   `src/main/resources/db.properties`
4. Build:
   ```
   mvn clean package
   ```
5. Deploy WAR (`target/ServletsJspApp.war`) to Tomcat `webapps` folder or run from IDE.
6. Open:
   `http://localhost:8080/ServletsJspApp/login.html`

## Default credentials and DB
- Login: username `admin`, password `1234`
- MySQL default user/password in properties: `root` / `root`
