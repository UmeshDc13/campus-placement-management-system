<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Companies</title>
</head>
<body>
<h2>Manage Companies</h2>

<h3>Add / Edit Company</h3>
<form action="AdminCompanyServlet" method="post">
    <!-- hidden id: empty for add, filled for edit -->
    <input type="hidden" name="id" value="<%= request.getAttribute("editId") != null ? request.getAttribute("editId") : "" %>">

    Name: <input type="text" name="name"
                 value="<%= request.getAttribute("editName") != null ? request.getAttribute("editName") : "" %>"
                 required><br><br>

    Role: <input type="text" name="role"
                 value="<%= request.getAttribute("editRole") != null ? request.getAttribute("editRole") : "" %>"><br><br>

    Package (LPA): <input type="number" step="0.01" name="package"
                 value="<%= request.getAttribute("editPkg") != null ? request.getAttribute("editPkg") : "" %>"><br><br>

    Location: <input type="text" name="location"
                 value="<%= request.getAttribute("editLocation") != null ? request.getAttribute("editLocation") : "" %>"><br><br>

    Skills Required: <input type="text" name="skills_required"
                 value="<%= request.getAttribute("editSkills") != null ? request.getAttribute("editSkills") : "" %>"><br><br>

    Min CGPA: <input type="number" step="0.01" max="10" min="0" name="min_cgpa"
                 value="<%= request.getAttribute("editMinCgpa") != null ? request.getAttribute("editMinCgpa") : "" %>"><br><br>

    Branches Allowed (e.g., CSE,ISE,ECE):
    <input type="text" name="branches_allowed"
           value="<%= request.getAttribute("editBranches") != null ? request.getAttribute("editBranches") : "" %>"><br><br>

    <button type="submit" name="action" value="save">Save Company</button>
</form>

<hr>

<h3>Existing Companies</h3>
<table border="1" cellpadding="5">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Role</th>
        <th>Package</th>
        <th>Location</th>
        <th>Skills</th>
        <th>Min CGPA</th>
        <th>Branches</th>
        <th>Actions</th>
    </tr>
    <%
        List<Map<String,Object>> companies =
            (List<Map<String,Object>>) request.getAttribute("companies");
        if (companies != null) {
            for (Map<String,Object> c : companies) {
    %>
    <tr>
        <td><%= c.get("id") %></td>
        <td><%= c.get("name") %></td>
        <td><%= c.get("role") %></td>
        <td><%= c.get("pkg") %></td>
        <td><%= c.get("location") %></td>
        <td><%= c.get("skills") %></td>
        <td><%= c.get("minCgpa") %></td>
        <td><%= c.get("branches") %></td>
        <td>
            <!-- Edit: calls servlet with action=edit&id -->
            <a href="AdminCompanyServlet?action=edit&id=<%= c.get("id") %>">Edit</a>
            &nbsp;|&nbsp;
            <!-- Delete: calls servlet with action=delete&id -->
            <a href="AdminCompanyServlet?action=delete&id=<%= c.get("id") %>"
               onclick="return confirm('Delete this company?');">Delete</a>
        </td>
    </tr>
    <%
            }
        }
    %>
</table>

</body>
</html>
