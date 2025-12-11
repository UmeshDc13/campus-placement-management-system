package com.admin;

import java.io.IOException;
import java.sql.*;
import java.util.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/AdminApplicantsServlet")
public class AdminApplicantsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("adminId") == null) {
            res.sendRedirect("admin-login.html");
            return;
        }

        String driveIdParam = req.getParameter("driveId");
        if (driveIdParam == null) {
            res.sendRedirect("AdminDriveServlet");
            return;
        }

        int driveId = Integer.parseInt(driveIdParam);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/placement", "root", "sql123");

            // 1) Get basic drive + company info (for heading)
            String driveSql =
                "SELECT d.id, d.drive_date, d.year, c.name AS company_name " +
                "FROM drive d JOIN company c ON d.company_id = c.id " +
                "WHERE d.id = ?";
            PreparedStatement psDrive = con.prepareStatement(driveSql);
            psDrive.setInt(1, driveId);
            ResultSet rsDrive = psDrive.executeQuery();
            if (rsDrive.next()) {
                req.setAttribute("driveId", rsDrive.getInt("id"));
                req.setAttribute("driveDate", rsDrive.getDate("drive_date"));
                req.setAttribute("driveYear", rsDrive.getString("year"));
                req.setAttribute("companyName", rsDrive.getString("company_name"));
            }
            rsDrive.close();
            psDrive.close();

            // 2) Get applicants for this drive
            List<Map<String,Object>> applicants = new ArrayList<>();

            String sql =
                "SELECT a.id, a.student_usn, a.status, a.stage, a.applied_at, " +
                "       s.name AS student_name, s.branch, s.cgpa " +
                "FROM application a " +
                "JOIN student s ON a.student_usn = s.usn " +
                "WHERE a.drive_id = ? " +
                "ORDER BY a.applied_at DESC";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, driveId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String,Object> row = new HashMap<>();
                row.put("appId", rs.getInt("id"));
                row.put("usn", rs.getString("student_usn"));
                row.put("studentName", rs.getString("student_name"));
                row.put("branch", rs.getString("branch"));
                row.put("cgpa", rs.getBigDecimal("cgpa"));
                row.put("status", rs.getString("status"));
                row.put("stage", rs.getString("stage"));
                row.put("appliedAt", rs.getTimestamp("applied_at"));
                applicants.add(row);
            }

            rs.close();
            ps.close();
            con.close();

            req.setAttribute("applicants", applicants);
            req.getRequestDispatcher("admin-applicants.jsp").forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("AdminDriveServlet");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("adminId") == null) {
            res.sendRedirect("admin-login.html");
            return;
        }

        String appIdParam = req.getParameter("appId");
        String status = req.getParameter("status");
        String stage = req.getParameter("stage");
        String driveIdParam = req.getParameter("driveId");

        if (appIdParam == null || driveIdParam == null) {
            res.sendRedirect("AdminDriveServlet");
            return;
        }

        int appId = Integer.parseInt(appIdParam);
        int driveId = Integer.parseInt(driveIdParam);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/placement", "root", "sql123");

            String sql = "UPDATE application SET status = ?, stage = ? WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, status);
            ps.setString(2, stage);
            ps.setInt(3, appId);
            ps.executeUpdate();
            ps.close();
            con.close();

            res.sendRedirect("AdminApplicantsServlet?driveId=" + driveId);

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("AdminApplicantsServlet?driveId=" + driveIdParam);
        }
    }
}
