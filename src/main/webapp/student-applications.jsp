<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>My Applications</title>
    <style>
        .timeline { display: flex; gap: 8px; font-size: 12px; }
        .step { padding: 4px 8px; border-radius: 12px; border: 1px solid #ccc; }
        .done { background: #c8e6c9; border-color: #2e7d32; }
        .current { background: #fff9c4; border-color: #f9a825; }
    </style>
</head>
<body>
<h2>My Applications</h2>

<table border="1" cellpadding="5">
    <tr>
        <th>Company</th>
        <th>Role</th>
        <th>Location</th>
        <th>Drive Date</th>
        <th>Status</th>
        <th>Timeline</th>
    </tr>
    <%
        List<Map<String,Object>> apps =
            (List<Map<String,Object>>) request.getAttribute("apps");
        if (apps != null) {
            for (Map<String,Object> a : apps) {
                String stage = (String)a.get("stage");
    %>
    <tr>
        <td><%= a.get("companyName") %></td>
        <td><%= a.get("role") %></td>
        <td><%= a.get("location") %></td>
        <td><%= a.get("driveDate") %></td>
        <td><%= a.get("status") %></td>
        <td>
            <div class="timeline">
                <span class="step <%= "APPLIED".equals(stage) 
                                      || "SHORTLISTED".equals(stage)
                                      || "INTERVIEW".equals(stage)
                                      || "SELECTED".equals(stage)
                                      || "REJECTED".equals(stage) ? "done" : "" %>">Applied</span>
                <span class="step <%= "SHORTLISTED".equals(stage)
                                      || "INTERVIEW".equals(stage)
                                      || "SELECTED".equals(stage)
                                      || "REJECTED".equals(stage) ? "current" : "" %>">Shortlisted</span>
                <span class="step <%= "INTERVIEW".equals(stage)
                                      || "SELECTED".equals(stage)
                                      || "REJECTED".equals(stage) ? "current" : "" %>">Interview</span>
                <span class="step <%= "SELECTED".equals(stage) ? "current" : "" %>">Selected</span>
                <span class="step <%= "REJECTED".equals(stage) ? "current" : "" %>">Rejected</span>
            </div>
        </td>
    </tr>
    <%
            }
        }
    %>
</table>

</body>
</html>
