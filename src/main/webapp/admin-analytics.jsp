<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Analytics</title>
</head>
<body>
<h2>Analytics Dashboard</h2>

<a href="admin-dashboard.jsp">Back to Dashboard</a>
<br><br>

<h3>Students per Branch</h3>
<table border="1" cellpadding="5">
    <tr><th>Branch</th><th>Students</th></tr>
    <%
        Map<String,Integer> spb =
            (Map<String,Integer>) request.getAttribute("studentsPerBranch");
        if (spb != null) {
            for (Map.Entry<String,Integer> e : spb.entrySet()) {
    %>
    <tr>
        <td><%= e.getKey() %></td>
        <td><%= e.getValue() %></td>
    </tr>
    <%
            }
        }
    %>
</table>

<h3>Applications per Company</h3>
<table border="1" cellpadding="5">
    <tr><th>Company</th><th>Applications</th></tr>
    <%
        Map<String,Integer> apc =
            (Map<String,Integer>) request.getAttribute("appsPerCompany");
        if (apc != null) {
            for (Map.Entry<String,Integer> e : apc.entrySet()) {
    %>
    <tr>
        <td><%= e.getKey() %></td>
        <td><%= e.getValue() %></td>
    </tr>
    <%
            }
        }
    %>
</table>

<h3>Highest Package Offered</h3>
<p>
    <%
        java.math.BigDecimal maxPkg =
            (java.math.BigDecimal) request.getAttribute("maxPkg");
        if (maxPkg != null) {
    %>
        Highest package: <%= maxPkg %> LPA
    <%
        } else {
    %>
        No package data yet.
    <%
        }
    %>
</p>

</body>
</html>
