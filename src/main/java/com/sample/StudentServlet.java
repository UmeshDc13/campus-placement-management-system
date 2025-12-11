package com.sample;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public StudentServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.getWriter().append("Served at: ").append(request.getContextPath());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");

        String USN = req.getParameter("usn");
        String NAME = req.getParameter("name");
        String EMAIL = req.getParameter("email");
        String PASSWORD = req.getParameter("password");
        String BRANCH = req.getParameter("branch");
        String CGPA = req.getParameter("cgpa");
        String SKILLS = req.getParameter("skills");
        String RESUME_LINK = req.getParameter("resume_link");

        System.out.println(USN + " " + NAME + " " + EMAIL + " " + PASSWORD + " "
                + BRANCH + " " + CGPA + " " + SKILLS + " " + RESUME_LINK);

        Connection con = null;
        PreparedStatement ps = null;

        try {
            // Correct driver class for MySQL 8+/9+
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/placement",
                    "root",
                    "sql123"
            );

            String sql = "INSERT INTO student " +
                    "(usn, name, email, password, branch, cgpa, skills, resume_link) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            ps = con.prepareStatement(sql);
            ps.setString(1, USN);
            ps.setString(2, NAME);
            ps.setString(3, EMAIL);
            ps.setString(4, PASSWORD);
            ps.setString(5, BRANCH);

            if (CGPA != null && !CGPA.isEmpty()) {
                ps.setBigDecimal(6, new BigDecimal(CGPA));
            } else {
                ps.setBigDecimal(6, null);
            }

            ps.setString(7, SKILLS);
            ps.setString(8, RESUME_LINK);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Data Inserted Successfully ✅");
                // After successful registration, go to Student Login page
                res.sendRedirect("StudentLogin.html");
            } else {
                System.out.println("Insert Failed ❌");
                req.setAttribute("message", "Registration failed!");
                req.getRequestDispatcher("Student.html").forward(req, res);
            }


        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("message", "Error: " + e.getMessage());
            req.getRequestDispatcher("Student.html").forward(req, res);
        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
