<%@ page import="com.bloodbank.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) response.sendRedirect("login.jsp");
%>
<!DOCTYPE html>
<html>
<head><title>Dashboard</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container py-5">
    <h1>Welcome, <%= user.getFullName() %>!</h1>
    <div class="mt-4">
        <a href="donor" class="btn btn-danger me-2">Manage Donors</a>
        <a href="request" class="btn btn-warning me-2">View Blood Requests</a>
        <a href="logout" class="btn btn-secondary">Logout</a>
    </div>
</div>
</body>
</html>
