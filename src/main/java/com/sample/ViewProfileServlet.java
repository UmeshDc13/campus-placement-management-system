package com.sample;

import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/ViewProfileServlet")
public class ViewProfileServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("studentUsn") == null) {
            res.sendRedirect("StudentLogin.html");
            return;
        }

        String usn = (String) session.getAttribute("studentUsn");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/placement",
                    "root", "sql123");

            String sql = "SELECT name, email, branch, cgpa, skills, resume_link " +
                         "FROM student WHERE usn = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, usn);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                req.setAttribute("name", rs.getString("name"));
                req.setAttribute("email", rs.getString("email"));
                req.setAttribute("branch", rs.getString("branch"));
                req.setAttribute("cgpa", rs.getBigDecimal("cgpa"));
                req.setAttribute("skills", rs.getString("skills"));
                req.setAttribute("resume_link", rs.getString("resume_link"));
            }

            rs.close();
            ps.close();
            con.close();

            req.getRequestDispatcher("student-profile.jsp").forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("student-dashboard.jsp");
        }
    }
}
