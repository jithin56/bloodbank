<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head><title>Register - BloodBank</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<script>
function toggleDonorFields() {
    var role = document.getElementById('role').value;
    var donorFields = document.getElementById('donorFields');
    donorFields.style.display = (role === 'donor') ? 'block' : 'none';
}
</script>
</head>
<body class="bg-light">
<div class="container py-5">
    <div class="row justify-content-center">
        <div class="col-md-8 col-lg-6">
            <div class="card shadow">
                <div class="card-body">
                    <h3 class="card-title text-center text-danger">Register</h3>
                    <% if(request.getAttribute("error") != null) { %>
                        <div class="alert alert-danger"><%= request.getAttribute("error") %></div>
                    <% } %>
                    <form action="register" method="post">
                        <div class="mb-3"><label>Username</label><input type="text" name="username" class="form-control" required></div>
                        <div class="mb-3"><label>Password</label><input type="password" name="password" class="form-control" required></div>
                        <div class="mb-3"><label>Full Name</label><input type="text" name="fullName" class="form-control" required></div>
                        <div class="mb-3"><label>Email</label><input type="email" name="email" class="form-control" required></div>
                        <div class="mb-3"><label>Role</label>
                            <select name="role" id="role" class="form-select" onchange="toggleDonorFields()">
                                <option value="donor">Donor</option><option value="admin">Admin</option>
                            </select>
                        </div>
                        <div id="donorFields">
                            <div class="mb-3"><label>Blood Group</label>
                                <select name="bloodGroup" class="form-select">
                                    <option value="A+">A+</option><option value="A-">A-</option>
                                    <option value="B+">B+</option><option value="B-">B-</option>
                                    <option value="AB+">AB+</option><option value="AB-">AB-</option>
                                    <option value="O+">O+</option><option value="O-">O-</option>
                                </select>
                            </div>
                            <div class="mb-3"><label>Contact</label><input type="text" name="contact" class="form-control"></div>
                            <div class="mb-3"><label>Address</label><input type="text" name="address" class="form-control"></div>
                        </div>
                        <button type="submit" class="btn btn-danger w-100">Register</button>
                    </form>
                    <p class="mt-3 text-center">Already have an account? <a href="login.jsp">Login</a></p>
                </div>
            </div>
        </div>
    </div>
</div>
<script>toggleDonorFields();</script>
</body>
</html>
