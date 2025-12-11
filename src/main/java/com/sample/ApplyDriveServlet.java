package com.sample;

import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/ApplyDriveServlet")
public class ApplyDriveServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("studentUsn") == null) {
            res.sendRedirect("StudentLogin.html");
            return;
        }

        String usn = (String) session.getAttribute("studentUsn");
        String driveId = req.getParameter("driveId");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/placement", "root", "sql123");

            String sql = "INSERT INTO application (student_usn, drive_id) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, usn);
            ps.setInt(2, Integer.parseInt(driveId));
            ps.executeUpdate();

            ps.close();
            con.close();

            res.sendRedirect("ListDrivesServlet");

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("ListDrivesServlet");
        }
    }
}
