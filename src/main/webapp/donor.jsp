<%@ page import="java.util.List" %>
<%@ page import="com.bloodbank.model.Donor" %>
<%@ page import="com.bloodbank.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) response.sendRedirect("login.jsp");
    List<Donor> donors = (List<Donor>) request.getAttribute("donors");
%>
<!DOCTYPE html>
<html>
<head><title>Donors</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container py-4">
    <h2 class="text-danger">Donor Management</h2>
    <div class="row">
        <div class="col-md-6">
            <h4>Add New Donor</h4>
            <form action="donor" method="post">
                <div class="mb-2"><label>Blood Group</label>
                    <select name="bloodGroup" class="form-select">
                        <option value="A+">A+</option><option value="A-">A-</option>
                        <option value="B+">B+</option><option value="B-">B-</option>
                        <option value="AB+">AB+</option><option value="AB-">AB-</option>
                        <option value="O+">O+</option><option value="O-">O-</option>
                    </select>
                </div>
                <div class="mb-2"><label>Contact</label><input type="text" name="contact" class="form-control" required></div>
                <div class="mb-2"><label>Address</label><input type="text" name="address" class="form-control"></div>
                <button type="submit" class="btn btn-danger">Add Donor</button>
            </form>
        </div>
        <div class="col-md-6">
            <h4>Existing Donors</h4>
            <table class="table table-bordered">
                <thead><tr><th>Blood Group</th><th>Contact</th><th>Available</th></tr></thead>
                <tbody>
                    <% if (donors != null) for (Donor d : donors) { %>
                        <tr><td><%= d.getBloodGroup() %></td><td><%= d.getContact() %></td><td><%= d.isAvailable() ? "Yes" : "No" %></td></tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    </div>
    <a href="dashboard.jsp" class="btn btn-secondary mt-3">Back to Dashboard</a>
</div>
</body>
</html>
