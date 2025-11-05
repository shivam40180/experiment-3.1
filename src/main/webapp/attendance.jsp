<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8"/>
    <title>Attendance Portal</title>
</head>
<body>
    <h2>Student Attendance Form</h2>
    <form action="AttendanceServlet" method="post">
        Student ID: <input type="text" name="sid" required><br><br>
        Date: <input type="date" name="date" required><br><br>
        Status:
        <select name="status">
            <option>Present</option>
            <option>Absent</option>
        </select><br><br>
        <input type="submit" value="Submit Attendance">
    </form>
    <br>
    <a href="login.html">Back to Login</a>
</body>
</html>
