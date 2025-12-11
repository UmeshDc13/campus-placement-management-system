<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Available Drives</title>

    <!-- Bootstrap CSS -->
    <link
      href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet"
      integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH"
      crossorigin="anonymous">
</head>
<body class="bg-light">

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
  <div class="container-fluid">
    <a class="navbar-brand" href="student-dashboard.jsp">Campus Placement Portal</a>
    <div class="d-flex">
      <a href="MyApplicationsServlet" class="btn btn-outline-light btn-sm me-2">
        My Applications
      </a>
      <a href="logout" class="btn btn-outline-light btn-sm">Logout</a>
    </div>
  </div>
</nav>

<div class="container mt-4">

  <div class="d-flex justify-content-between align-items-center mb-3">
    <div>
      <h2 class="text-primary mb-1">Available Companies & Drives</h2>
      <p class="text-muted mb-0">Browse active placement drives and apply.</p>
    </div>
    <a href="student-dashboard.jsp" class="btn btn-sm btn-secondary">
      ← Back to Dashboard
    </a>
  </div>

  <div class="card shadow-sm">
    <div class="card-body">

      <%
          List<Map<String,Object>> drives =
              (List<Map<String,Object>>) request.getAttribute("drives");
          if (drives != null && !drives.isEmpty()) {
      %>

      <div class="table-responsive">
        <table class="table table-striped table-hover align-middle">
          <thead class="table-primary">
            <tr>
              <th>Company</th>
              <th>Role</th>
              <th>Location</th>
              <th>Package</th>
              <th>Date</th>
              <th class="text-center">Action</th>
            </tr>
          </thead>
          <tbody>
          <%
              for (Map<String,Object> d : drives) {
          %>
            <tr>
              <td><strong><%= d.get("companyName") %></strong></td>
              <td><%= d.get("role") %></td>
              <td><%= d.get("location") %></td>
              <td><span class="badge bg-success"><%= d.get("pkg") %></span></td>
              <td><%= d.get("date") %></td>
              <td class="text-center">
                <form action="ApplyDriveServlet" method="post" class="d-inline">
                  <input type="hidden" name="driveId" value="<%= d.get("id") %>">
                  <button type="submit" class="btn btn-sm btn-primary">
                    Apply
                  </button>
                </form>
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
        No drives available right now. Please check back later.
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
