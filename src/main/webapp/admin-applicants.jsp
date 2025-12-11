<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Drive Applicants</title>

    <!-- Bootstrap CSS -->
    <link
      href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet"
      integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH"
      crossorigin="anonymous">
</head>
<body class="bg-light">

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
  <div class="container-fluid">
    <a class="navbar-brand" href="admin-dashboard.jsp">Placement Admin Panel</a>
    <div class="d-flex">
      <a href="AdminDriveServlet" class="btn btn-outline-light btn-sm me-2">
        Drives
      </a>
      <a href="logout" class="btn btn-outline-light btn-sm">Logout</a>
    </div>
  </div>
</nav>

<div class="container mt-4">

  <!-- Heading -->
  <div class="d-flex justify-content-between align-items-center mb-3">
    <div>
      <h2 class="text-primary mb-1">
        Applicants for
        <span class="fw-semibold"><%= request.getAttribute("companyName") %></span>
      </h2>
      <p class="text-muted mb-0">
        Drive Date:
        <span class="fw-semibold"><%= request.getAttribute("driveDate") %></span>
        &nbsp;|&nbsp; Batch:
        <span class="fw-semibold"><%= request.getAttribute("driveYear") %></span>
      </p>
    </div>
    <a href="AdminDriveServlet" class="btn btn-sm btn-secondary">
      ← Back to Drives
    </a>
  </div>

  <div class="card shadow-sm">
    <div class="card-body">

      <%
          List<Map<String,Object>> applicants =
              (List<Map<String,Object>>) request.getAttribute("applicants");
          if (applicants != null && !applicants.isEmpty()) {
      %>

      <div class="table-responsive">
        <table class="table table-striped table-hover align-middle">
          <thead class="table-dark">
            <tr>
              <th>USN</th>
              <th>Name</th>
              <th>Branch</th>
              <th>CGPA</th>
              <th>Applied At</th>
              <th>Status</th>
              <th>Stage</th>
              <th class="text-center">Update</th>
            </tr>
          </thead>
          <tbody>
          <%
              for (Map<String,Object> a : applicants) {
                  String status = (String) a.get("status");
                  String stage  = (String) a.get("stage");
          %>
            <tr>
              <td><%= a.get("usn") %></td>
              <td><strong><%= a.get("studentName") %></strong></td>
              <td><%= a.get("branch") %></td>
              <td><span class="badge bg-info text-dark"><%= a.get("cgpa") %></span></td>
              <td><%= a.get("appliedAt") %></td>
              <td>
                <form action="AdminApplicantsServlet" method="post" class="row g-2 align-items-center">
                  <input type="hidden" name="appId" value="<%= a.get("appId") %>">
                  <input type="hidden" name="driveId" value="<%= request.getAttribute("driveId") %>">

                  <div class="col-12 col-lg-5">
                    <select name="status" class="form-select form-select-sm">
                      <option value="APPLIED"     <%= "APPLIED".equals(status)     ? "selected" : "" %>>APPLIED</option>
                      <option value="SHORTLISTED" <%= "SHORTLISTED".equals(status) ? "selected" : "" %>>SHORTLISTED</option>
                      <option value="INTERVIEW"   <%= "INTERVIEW".equals(status)   ? "selected" : "" %>>INTERVIEW</option>
                      <option value="SELECTED"    <%= "SELECTED".equals(status)    ? "selected" : "" %>>SELECTED</option>
                      <option value="REJECTED"    <%= "REJECTED".equals(status)    ? "selected" : "" %>>REJECTED</option>
                    </select>
                  </div>

                  <div class="col-12 col-lg-5">
                    <select name="stage" class="form-select form-select-sm">
                      <option value="APPLIED"     <%= "APPLIED".equals(stage)     ? "selected" : "" %>>APPLIED</option>
                      <option value="SHORTLISTED" <%= "SHORTLISTED".equals(stage) ? "selected" : "" %>>SHORTLISTED</option>
                      <option value="INTERVIEW"   <%= "INTERVIEW".equals(stage)   ? "selected" : "" %>>INTERVIEW</option>
                      <option value="SELECTED"    <%= "SELECTED".equals(stage)    ? "selected" : "" %>>SELECTED</option>
                      <option value="REJECTED"    <%= "REJECTED".equals(stage)    ? "selected" : "" %>>REJECTED</option>
                    </select>
                  </div>

                  <div class="col-12 col-lg-2 text-lg-center">
                    <button type="submit" class="btn btn-sm btn-primary">
                      Save
                    </button>
                  </div>
                </form>
              </td>
              <td>
                <%
                    // Optional: colored badge display (read-only view)
                    if ("SELECTED".equals(status)) {
                %>
                  <span class="badge bg-success">Selected</span>
                <%
                    } else if ("REJECTED".equals(status)) {
                %>
                  <span class="badge bg-danger">Rejected</span>
                <%
                    } else if ("SHORTLISTED".equals(status)) {
                %>
                  <span class="badge bg-warning text-dark">Shortlisted</span>
                <%
                    } else if ("INTERVIEW".equals(status)) {
                %>
                  <span class="badge bg-info text-dark">Interview</span>
                <%
                    } else {
                %>
                  <span class="badge bg-secondary">Applied</span>
                <%
                    }
                %>
              </td>
            </tr>
          <%
              }
          %>
          </tbody>
        </table>
      </div>

      <%
          } else {
      %>
      <div class="alert alert-info mb-0" role="alert">
        No applicants for this drive yet.
      </div>
      <%
          }
      %>

    </div>
  </div>

</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"
        integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz"
        crossorigin="anonymous"></script>
</body>
</html>
