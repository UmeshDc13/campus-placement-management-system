package com.sample;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/ListDrivesServlet")
public class ListDrivesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("studentUsn") == null) {
            res.sendRedirect("StudentLogin.html");
            return;
        }

        List<Map<String, Object>> drives = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/placement", "root", "sql123");

            String sql =
                "SELECT d.id, c.name, c.role, c.location, c.package, " +
                "       d.drive_date " +
                "FROM drive d " +
                "JOIN company c ON d.company_id = c.id";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                row.put("id", rs.getInt("id"));
                row.put("companyName", rs.getString("name"));
                row.put("role", rs.getString("role"));
                row.put("location", rs.getString("location"));
                row.put("pkg", rs.getBigDecimal("package"));
                row.put("date", rs.getDate("drive_date"));
                drives.add(row);
            }

            rs.close();
            ps.close();
            con.close();

            System.out.println("Drives found: " + drives.size());

            req.setAttribute("drives", drives);
            req.getRequestDispatcher("student-drives.jsp").forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("student-dashboard.jsp");
        }
    }
}
