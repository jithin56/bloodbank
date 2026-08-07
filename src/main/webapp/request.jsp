<%@ page import="java.util.List" %>
<%@ page import="com.bloodbank.model.BloodRequest" %>
<%@ page import="com.bloodbank.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) response.sendRedirect("login.jsp");
    List<BloodRequest> requests = (List<BloodRequest>) request.getAttribute("requests");
%>
<!DOCTYPE html>
<html>
<head><title>Blood Requests</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container py-4">
    <h2 class="text-warning">Blood Requirements</h2>
    <div class="row">
        <div class="col-md-6">
            <h4>Post New Request</h4>
            <form action="request" method="post">
                <div class="mb-2"><label>Blood Group</label>
                    <select name="bloodGroup" class="form-select">
                        <option value="A+">A+</option><option value="A-">A-</option>
                        <option value="B+">B+</option><option value="B-">B-</option>
                        <option value="AB+">AB+</option><option value="AB-">AB-</option>
                        <option value="O+">O+</option><option value="O-">O-</option>
                    </select>
                </div>
                <div class="mb-2"><label>Hospital</label><input type="text" name="hospital" class="form-control" required></div>
                <div class="mb-2"><label>City</label><input type="text" name="city" class="form-control" required></div>
                <div class="mb-2"><label>Urgency</label>
                    <select name="urgency" class="form-select">
                        <option value="High">High</option><option value="Medium">Medium</option><option value="Low">Low</option>
                    </select>
                </div>
                <div class="mb-2"><label>Contact</label><input type="text" name="contact" class="form-control" required></div>
                <button type="submit" class="btn btn-warning">Post Request</button>
            </form>
        </div>
        <div class="col-md-6">
            <h4>Pending Requests</h4>
            <table class="table table-bordered">
                <thead><tr><th>Blood Group</th><th>Hospital</th><th>City</th><th>Urgency</th></tr></thead>
                <tbody>
                    <% if (requests != null) for (BloodRequest r : requests) { %>
                        <tr>
                            <td><%= r.getBloodGroup() %></td>
                            <td><%= r.getHospital() %></td>
                            <td><%= r.getCity() %></td>
                            <td><span class="badge bg-<%= r.getUrgency().equals("High")?"danger":"warning" %>"><%= r.getUrgency() %></span></td>
                        </tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    </div>
    <a href="dashboard.jsp" class="btn btn-secondary mt-3">Back to Dashboard</a>
</div>
</body>
</html>
