<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head><title>Login - BloodBank</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="css/style.css">
</head>
<body class="bg-light">
<div class="container py-5">
    <div class="row justify-content-center">
        <div class="col-md-6 col-lg-4">
            <div class="card shadow">
                <div class="card-body">
                    <h3 class="card-title text-center text-danger">BloodBank Login</h3>
                    <% if(request.getAttribute("error") != null) { %>
                        <div class="alert alert-danger"><%= request.getAttribute("error") %></div>
                    <% } %>
                    <% if(request.getAttribute("message") != null) { %>
                        <div class="alert alert-success"><%= request.getAttribute("message") %></div>
                    <% } %>
                    <form action="login" method="post">
                        <div class="mb-3"><label>Username</label><input type="text" name="username" class="form-control" required></div>
                        <div class="mb-3"><label>Password</label><input type="password" name="password" class="form-control" required></div>
                        <button type="submit" class="btn btn-danger w-100">Login</button>
                    </form>
                    <p class="mt-3 text-center">Don't have an account? <a href="register.jsp">Register</a></p>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>
