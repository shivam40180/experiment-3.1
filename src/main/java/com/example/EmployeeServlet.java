package com.example;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class EmployeeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String id = request.getParameter("empid");

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/company", "root", "root");

            if (id != null && !id.isEmpty()) {
                ps = con.prepareStatement("SELECT * FROM Employee WHERE EmpID = ?");
                ps.setInt(1, Integer.parseInt(id));
            } else {
                ps = con.prepareStatement("SELECT * FROM Employee");
            }

            rs = ps.executeQuery();

            out.println("<h2>Employee Records</h2>");
            out.println("<table border='1'><tr><th>ID</th><th>Name</th><th>Salary</th></tr>");
            boolean any = false;
            while (rs.next()) {
                any = true;
                out.println("<tr><td>" + rs.getInt("EmpID") + "</td><td>" +
                        rs.getString("Name") + "</td><td>" + rs.getDouble("Salary") + "</td></tr>");
            }
            if (!any) {
                out.println("<tr><td colspan='3'>No records found</td></tr>");
            }
            out.println("</table>");
            out.println("<br><a href='employee.html'>Back</a>");
        } catch (Exception e) {
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        } finally {
            try { if (rs!=null) rs.close(); } catch(Exception e){}
            try { if (ps!=null) ps.close(); } catch(Exception e){}
            try { if (con!=null) con.close(); } catch(Exception e){}
        }
    }
}
