<%@ page session="true" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Dashboard</title>

    <!-- Bootstrap CSS -->
    <link
      href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet"
      integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH"
      crossorigin="anonymous">
</head>
<body class="bg-light">

<!-- Top Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
  <div class="container-fluid">
    <a class="navbar-brand" href="#">Campus Placement Portal</a>
    <div class="d-flex">
      <span class="navbar-text me-3">
        <strong>
          <%= session.getAttribute("studentName") != null
                ? session.getAttribute("studentName")
                : "Student" %>
        </strong>
        &nbsp;| USN:
        <%= session.getAttribute("studentUsn") != null
                ? session.getAttribute("studentUsn")
                : "-" %>
      </span>
      <a href="logout" class="btn btn-outline-light btn-sm">Logout</a>
    </div>
  </div>
</nav>

<div class="container mt-4">

  <!-- Page heading -->
  <div class="row mb-4">
    <div class="col">
      <h2 class="text-primary">
        Welcome,
        <%= session.getAttribute("studentName") != null
                ? session.getAttribute("studentName")
                : "Student" %>
      </h2>
      <p class="text-muted mb-0">
        Use the options below to manage your profile and placement activities.
      </p>
    </div>
  </div>

  <!-- Dashboard cards -->
  <div class="row g-3">

    <!-- View / Update Profile -->
    <div class="col-md-3">
      <div class="card shadow-sm h-100 border-0">
        <div class="card-body">
          <h5 class="card-title text-primary">Profile</h5>
          <p class="card-text text-muted">
            View and update your personal and academic details.
          </p>
          <a href="ViewProfileServlet" class="btn btn-sm btn-primary">
            View / Update Profile
          </a>
        </div>
      </div>
    </div>

    <!-- View Companies and Drives -->
    <div class="col-md-3">
      <div class="card shadow-sm h-100 border-0">
        <div class="card-body">
          <h5 class="card-title text-success">Companies & Drives</h5>
          <p class="card-text text-muted">
            Explore current company drives and apply for suitable roles.
          </p>
          <a href="ListDrivesServlet" class="btn btn-sm btn-success">
            View Companies & Drives
          </a>
        </div>
      </div>
    </div>

    <!-- View Applications -->
    <div class="col-md-3">
      <div class="card shadow-sm h-100 border-0">
        <div class="card-body">
          <h5 class="card-title text-info">My Applications</h5>
          <p class="card-text text-muted">
            Track your applications and check current status.
          </p>
          <a href="MyApplicationsServlet" class="btn btn-sm btn-info text-white">
            View Applications
          </a>
        </div>
      </div>
    </div>

    <!-- Logout shortcut -->
    <div class="col-md-3">
      <div class="card shadow-sm h-100 border-0">
        <div class="card-body">
          <h5 class="card-title text-danger">Logout</h5>
          <p class="card-text text-muted">
            Safely sign out from your placement account.
          </p>
          <a href="logout" class="btn btn-sm btn-danger">
            Logout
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
