package com.admin;

import java.io.IOException;
import java.sql.*;
import java.util.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/AdminDriveServlet")
public class AdminDriveServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("adminId") == null) {
            res.sendRedirect("admin-login.html");
            return;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/placement", "root", "sql123");

            // 1) load companies for dropdown
            List<Map<String,Object>> companies = new ArrayList<>();
            String sqlCompanies = "SELECT id, name FROM company ORDER BY name";
            PreparedStatement psC = con.prepareStatement(sqlCompanies);
            ResultSet rsC = psC.executeQuery();
            while (rsC.next()) {
                Map<String,Object> c = new HashMap<>();
                c.put("id", rsC.getInt("id"));
                c.put("name", rsC.getString("name"));
                companies.add(c);
            }
            rsC.close();
            psC.close();

            // 2) load existing drives (join with company)
            List<Map<String,Object>> drives = new ArrayList<>();
            String sqlDrives =
                    "SELECT d.id, d.drive_date, d.year, d.notes, " +
                    "c.name AS company_name " +
                    "FROM drive d JOIN company c ON d.company_id = c.id " +
                    "ORDER BY d.drive_date DESC";
            PreparedStatement psD = con.prepareStatement(sqlDrives);
            ResultSet rsD = psD.executeQuery();
            while (rsD.next()) {
                Map<String,Object> d = new HashMap<>();
                d.put("id", rsD.getInt("id"));
                d.put("date", rsD.getDate("drive_date"));
                d.put("year", rsD.getString("year"));
                d.put("notes", rsD.getString("notes"));
                d.put("companyName", rsD.getString("company_name"));
                drives.add(d);
            }
            rsD.close();
            psD.close();
            con.close();

            req.setAttribute("companies", companies);
            req.setAttribute("drives", drives);
            req.getRequestDispatcher("admin-drives.jsp").forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("admin-dashboard.jsp");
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

        String companyId = req.getParameter("company_id");
        String driveDate = req.getParameter("drive_date"); // yyyy-MM-dd
        String year = req.getParameter("year");
        String notes = req.getParameter("notes");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/placement", "root", "sql123");

            String sql = "INSERT INTO drive (company_id, drive_date, year, notes) " +
                         "VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(companyId));
            ps.setDate(2, java.sql.Date.valueOf(driveDate));
            ps.setString(3, year);
            ps.setString(4, notes);
            ps.executeUpdate();
            ps.close();
            con.close();

            res.sendRedirect("AdminDriveServlet");

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("AdminDriveServlet");
        }
    }
}
