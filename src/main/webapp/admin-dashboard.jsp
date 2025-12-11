<%@ page session="true" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>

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
      <span class="navbar-text text-white me-3">
        Logged in as:
        <strong>
          <%= session.getAttribute("adminUser") != null
                  ? session.getAttribute("adminUser")
                  : "Admin" %>
        </strong>
      </span>
      <a href="logout" class="btn btn-outline-light btn-sm">Logout</a>
    </div>
  </div>
</nav>

<div class="container mt-4">

  <!-- Heading -->
  <div class="row mb-4">
    <div class="col">
      <h2 class="text-dark mb-1">Admin Dashboard</h2>
      <p class="text-muted mb-0">
        Manage companies, drives, applicants, and view analytics.
      </p>
    </div>
  </div>

  <!-- Cards row -->
  <div class="row g-3">

    <!-- Manage Companies -->
    <div class="col-md-3">
      <div class="card shadow-sm h-100 border-0">
        <div class="card-body">
          <h5 class="card-title text-primary">Companies</h5>
          <p class="card-text text-muted">
            Add, edit, or remove companies participating in placements.
          </p>
          <a href="AdminCompanyServlet" class="btn btn-sm btn-primary">
            Manage Companies
          </a>
        </div>
      </div>
    </div>

    <!-- Manage Drives -->
    <div class="col-md-3">
      <div class="card shadow-sm h-100 border-0">
        <div class="card-body">
          <h5 class="card-title text-success">Drives</h5>
          <p class="card-text text-muted">
            Schedule and manage placement drives for companies.
          </p>
          <a href="AdminDriveServlet" class="btn btn-sm btn-success">
            Manage Drives
          </a>
        </div>
      </div>
    </div>

    <!-- View Applicants -->
    <div class="col-md-3">
      <div class="card shadow-sm h-100 border-0">
        <div class="card-body">
          <h5 class="card-title text-info">Applicants</h5>
          <p class="card-text text-muted">
            View student applications and update their statuses.
          </p>
          <!-- In practise, applicants are usually per drive; this can go to a list page -->
          <a href="AdminDriveServlet" class="btn btn-sm btn-info text-white">
            View Applicants
          </a>
        </div>
      </div>
    </div>

    <!-- Analytics Dashboard -->
    <div class="col-md-3">
      <div class="card shadow-sm h-100 border-0">
        <div class="card-body">
          <h5 class="card-title text-warning">Analytics</h5>
          <p class="card-text text-muted">
            See summary stats of students, drives, and applications.
          </p>
          <a href="AdminAnalyticsServlet" class="btn btn-sm btn-warning text-dark">
            Analytics Dashboard
          </a>
        </div>
      </div>
    </div>

  </div>

</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"
        integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz"
        crossorigin="anonymous"></script>
</body>
</html>
