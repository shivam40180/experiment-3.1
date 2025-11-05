package com.example;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        // Hardcoded validation
        if ("admin".equals(user) && "1234".equals(pass)) {
            out.println("<h2>Welcome, " + user + "!</h2>");
            out.println("<a href='employee.html'>Employee Page</a><br>");
            out.println("<a href='attendance.jsp'>Attendance Portal</a>");
        } else {
            out.println("<h2 style='color:red;'>Invalid username or password!</h2>");
            out.println("<a href='login.html'>Try again</a>");
        }
        out.close();
    }
}
