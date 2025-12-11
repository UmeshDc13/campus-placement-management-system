package com.admin;

import java.io.IOException;
import java.sql.*;
import java.util.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/AdminCompanyServlet")
public class AdminCompanyServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("adminId") == null) {
            res.sendRedirect("admin-login.html");
            return;
        }

        String action = req.getParameter("action");
        String idParam = req.getParameter("id");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/placement", "root", "sql123");

            if ("edit".equals(action) && idParam != null) {
                // load one company into request attributes for editing
                int id = Integer.parseInt(idParam);
                String sql = "SELECT * FROM company WHERE id = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    req.setAttribute("editId", rs.getInt("id"));
                    req.setAttribute("editName", rs.getString("name"));
                    req.setAttribute("editRole", rs.getString("role"));
                    req.setAttribute("editPkg", rs.getBigDecimal("package"));
                    req.setAttribute("editLocation", rs.getString("location"));
                    req.setAttribute("editSkills", rs.getString("skills_required"));
                    req.setAttribute("editMinCgpa", rs.getBigDecimal("min_cgpa"));
                    req.setAttribute("editBranches", rs.getString("branches_allowed"));
                }
                rs.close();
                ps.close();
            } else if ("delete".equals(action) && idParam != null) {
                int id = Integer.parseInt(idParam);
                String sql = "DELETE FROM company WHERE id = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, id);
                ps.executeUpdate();
                ps.close();
                // after delete, redirect to clear query string
                con.close();
                res.sendRedirect("AdminCompanyServlet");
                return;
            }

            // always load full company list
            List<Map<String, Object>> companies = new ArrayList<>();
            String sqlAll = "SELECT * FROM company ORDER BY name";
            PreparedStatement psAll = con.prepareStatement(sqlAll);
            ResultSet rsAll = psAll.executeQuery();
            while (rsAll.next()) {
                Map<String, Object> row = new HashMap<>();
                row.put("id", rsAll.getInt("id"));
                row.put("name", rsAll.getString("name"));
                row.put("role", rsAll.getString("role"));
                row.put("pkg", rsAll.getBigDecimal("package"));
                row.put("location", rsAll.getString("location"));
                row.put("skills", rsAll.getString("skills_required"));
                row.put("minCgpa", rsAll.getBigDecimal("min_cgpa"));
                row.put("branches", rsAll.getString("branches_allowed"));
                companies.add(row);
            }
            rsAll.close();
            psAll.close();
            con.close();

            req.setAttribute("companies", companies);
            req.getRequestDispatcher("admin-companies.jsp").forward(req, res);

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

        String action = req.getParameter("action");
        if (!"save".equals(action)) {
            res.sendRedirect("AdminCompanyServlet");
            return;
        }

        String idParam = req.getParameter("id");
        String name = req.getParameter("name");
        String role = req.getParameter("role");
        String pkgStr = req.getParameter("package");
        String location = req.getParameter("location");
        String skills = req.getParameter("skills_required");
        String minCgpaStr = req.getParameter("min_cgpa");
        String branches = req.getParameter("branches_allowed");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/placement", "root", "sql123");

            if (idParam == null || idParam.isEmpty()) {
                // INSERT (Add)
                String sql = "INSERT INTO company " +
                        "(name, role, package, location, skills_required, min_cgpa, branches_allowed) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, name);
                ps.setString(2, role);
                if (pkgStr != null && !pkgStr.isEmpty()) {
                    ps.setBigDecimal(3, new java.math.BigDecimal(pkgStr));
                } else {
                    ps.setBigDecimal(3, null);
                }
                ps.setString(4, location);
                ps.setString(5, skills);
                if (minCgpaStr != null && !minCgpaStr.isEmpty()) {
                    ps.setBigDecimal(6, new java.math.BigDecimal(minCgpaStr));
                } else {
                    ps.setBigDecimal(6, null);
                }
                ps.setString(7, branches);
                ps.executeUpdate();
                ps.close();
            } else {
                // UPDATE (Edit)
                int id = Integer.parseInt(idParam);
                String sql = "UPDATE company SET name=?, role=?, package=?, location=?, " +
                        "skills_required=?, min_cgpa=?, branches_allowed=? WHERE id=?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, name);
                ps.setString(2, role);
                if (pkgStr != null && !pkgStr.isEmpty()) {
                    ps.setBigDecimal(3, new java.math.BigDecimal(pkgStr));
                } else {
                    ps.setBigDecimal(3, null);
                }
                ps.setString(4, location);
                ps.setString(5, skills);
                if (minCgpaStr != null && !minCgpaStr.isEmpty()) {
                    ps.setBigDecimal(6, new java.math.BigDecimal(minCgpaStr));
                } else {
                    ps.setBigDecimal(6, null);
                }
                ps.setString(7, branches);
                ps.setInt(8, id);
                ps.executeUpdate();
                ps.close();
            }

            con.close();
            res.sendRedirect("AdminCompanyServlet");

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("AdminCompanyServlet");
        }
    }
}
