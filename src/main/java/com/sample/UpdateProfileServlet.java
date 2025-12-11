package com.sample;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/UpdateProfileServlet")
public class UpdateProfileServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("studentUsn") == null) {
            res.sendRedirect("StudentLogin.html");
            return;
        }

        String usn = req.getParameter("usn");
        String name = req.getParameter("name");
        String branch = req.getParameter("branch");
        String cgpaStr = req.getParameter("cgpa");
        String skills = req.getParameter("skills");
        String resume = req.getParameter("resume_link");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/placement",
                    "root", "sql123");

            String sql = "UPDATE student SET name=?, branch=?, cgpa=?, skills=?, resume_link=? WHERE usn=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, branch);

            if (cgpaStr != null && !cgpaStr.isEmpty()) {
                ps.setBigDecimal(3, new BigDecimal(cgpaStr));
            } else {
                ps.setBigDecimal(3, null);
            }

            ps.setString(4, skills);
            ps.setString(5, resume);
            ps.setString(6, usn);

            int rows = ps.executeUpdate();
            ps.close();
            con.close();

            if (rows > 0) {
                // Update name in session too
                session.setAttribute("studentName", name);
            }

            res.sendRedirect("ViewProfileServlet");

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("ViewProfileServlet");
        }
    }
}
