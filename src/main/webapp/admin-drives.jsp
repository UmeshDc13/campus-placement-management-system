<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Drives</title>
</head>
<body>
<h2>Manage Drives</h2>

<h3>Create New Drive</h3>
<form action="AdminDriveServlet" method="post">
    Company:
    <select name="company_id" required>
        <option value="">-- Select Company --</option>
        <%
            List<Map<String,Object>> companies =
                (List<Map<String,Object>>) request.getAttribute("companies");
            if (companies != null) {
                for (Map<String,Object> c : companies) {
        %>
        <option value="<%= c.get("id") %>"><%= c.get("name") %></option>
        <%
                }
            }
        %>
    </select><br><br>

    Drive Date:
    <input type="date" name="drive_date" required><br><br>

    Year/Batch:
    <input type="text" name="year" placeholder="2025" required><br><br>

    Notes:
    <input type="text" name="notes" placeholder="Online test + technical + HR"><br><br>

    <button type="submit">Create Drive</button>
</form>

<hr>

<h3>Existing Drives</h3>
<table border="1" cellpadding="5">
    <tr>
        <th>ID</th>
        <th>Company</th>
        <th>Date</th>
        <th>Year</th>
        <th>Notes</th>
        <th>Applicants</th>
    </tr>
    <%
        List<Map<String,Object>> drives =
            (List<Map<String,Object>>) request.getAttribute("drives");
        if (drives != null) {
            for (Map<String,Object> d : drives) {
    %>
    <tr>
        <td><%= d.get("id") %></td>
        <td><%= d.get("companyName") %></td>
        <td><%= d.get("date") %></td>
        <td><%= d.get("year") %></td>
        <td><%= d.get("notes") %></td>
        <td>
            <a href="AdminApplicantsServlet?driveId=<%= d.get("id") %>">
                View Applicants
            </a>
        </td>
    </tr>
    <%
            }
        }
    %>
</table>

</body>
</html>
