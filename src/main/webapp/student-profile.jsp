<%@ page session="true" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Profile</title>
</head>
<body>
<h2>My Profile</h2>

<form action="UpdateProfileServlet" method="post">
    USN: <input type="text" name="usn" value="<%= session.getAttribute("studentUsn") %>" readonly><br><br>

    Name: <input type="text" name="name" value="<%= request.getAttribute("name") %>"><br><br>

    Email: <input type="email" name="email" value="<%= request.getAttribute("email") %>" readonly><br><br>

    Branch: <input type="text" name="branch" value="<%= request.getAttribute("branch") %>"><br><br>

    CGPA: <input type="number" step="0.01" max="10" min="0" name="cgpa"
                 value="<%= request.getAttribute("cgpa") %>"><br><br>

    Skills: <textarea name="skills"><%= request.getAttribute("skills") %></textarea><br><br>

    Resume link: <input type="url" name="resume_link" value="<%= request.getAttribute("resume_link") %>"><br><br>

    <button type="submit">Update Profile</button>
</form>

</body>
</html>
