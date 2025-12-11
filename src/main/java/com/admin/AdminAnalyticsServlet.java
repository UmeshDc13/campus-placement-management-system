package com.admin;

import java.io.IOException;
import java.sql.*;
import java.util.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/AdminAnalyticsServlet")
public class AdminAnalyticsServlet extends HttpServlet {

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

            // 1) Students per branch
            Map<String,Integer> studentsPerBranch = new LinkedHashMap<>();
            String sql1 = "SELECT branch, COUNT(*) AS cnt FROM student GROUP BY branch";
            PreparedStatement ps1 = con.prepareStatement(sql1);
            ResultSet rs1 = ps1.executeQuery();
            while (rs1.next()) {
                studentsPerBranch.put(rs1.getString("branch"), rs1.getInt("cnt"));
            }
            rs1.close();
            ps1.close();

            // 2) Applications per company
            Map<String,Integer> appsPerCompany = new LinkedHashMap<>();
            String sql2 =
                "SELECT c.name AS company_name, COUNT(*) AS cnt " +
                "FROM application a " +
                "JOIN drive d ON a.drive_id = d.id " +
                "JOIN company c ON d.company_id = c.id " +
                "GROUP BY c.name";
            PreparedStatement ps2 = con.prepareStatement(sql2);
            ResultSet rs2 = ps2.executeQuery();
            while (rs2.next()) {
                appsPerCompany.put(rs2.getString("company_name"), rs2.getInt("cnt"));
            }
            rs2.close();
            ps2.close();

            // 3) Highest package
            java.math.BigDecimal maxPkg = null;
            String sql3 = "SELECT MAX(package) AS max_pkg FROM company";
            PreparedStatement ps3 = con.prepareStatement(sql3);
            ResultSet rs3 = ps3.executeQuery();
            if (rs3.next()) {
                maxPkg = rs3.getBigDecimal("max_pkg");
            }
            rs3.close();
            ps3.close();

            con.close();

            req.setAttribute("studentsPerBranch", studentsPerBranch);
            req.setAttribute("appsPerCompany", appsPerCompany);
            req.setAttribute("maxPkg", maxPkg);

            req.getRequestDispatcher("admin-analytics.jsp").forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("admin-dashboard.jsp");
        }
    }
}
