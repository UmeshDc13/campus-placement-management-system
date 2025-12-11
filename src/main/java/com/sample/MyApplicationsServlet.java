package com.sample;

import java.io.IOException;
import java.sql.*;
import java.util.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/MyApplicationsServlet")
public class MyApplicationsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("studentUsn") == null) {
            res.sendRedirect("StudentLogin.html");
            return;
        }

        String usn = (String) session.getAttribute("studentUsn");
        List<Map<String,Object>> apps = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/placement", "root", "sql123");

            String sql =
                "SELECT a.id, a.status, a.stage, a.applied_at, " +
                "c.name AS company_name, c.role, c.location, d.drive_date " +
                "FROM application a " +
                "JOIN drive d ON a.drive_id = d.id " +
                "JOIN company c ON d.company_id = c.id " +
                "WHERE a.student_usn = ? " +
                "ORDER BY a.applied_at DESC";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, usn);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String,Object> row = new HashMap<>();
                row.put("id", rs.getInt("id"));
                row.put("companyName", rs.getString("company_name"));
                row.put("role", rs.getString("role"));
                row.put("location", rs.getString("location"));
                row.put("driveDate", rs.getDate("drive_date"));
                row.put("status", rs.getString("status"));
                row.put("stage", rs.getString("stage"));
                row.put("appliedAt", rs.getTimestamp("applied_at"));
                apps.add(row);
            }

            rs.close();
            ps.close();
            con.close();

            req.setAttribute("apps", apps);
            req.getRequestDispatcher("student-applications.jsp").forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("student-dashboard.jsp");
        }
    }
}
