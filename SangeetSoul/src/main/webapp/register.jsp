<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Register - SangeetSoul</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/register.css">
</head>
<body>
<header class="topbar">
    <div class="brand">SangeetSoul</div>
    <nav>
        <a href="${pageContext.request.contextPath}/home">Home</a>
        <a href="${pageContext.request.contextPath}/login">Login</a>
    </nav>
</header>

<main class="register-wrap">
    <div class="register-card">
        <h2>Create your SangeetSoul account</h2>
        <% if (request.getAttribute("error") != null) { %>
            <div class="error-box"><%=request.getAttribute("error")%></div>
        <% } %>
        <form action="${pageContext.request.contextPath}/register" method="post">
            <div class="row">
                <div><label>First Name</label><input type="text" name="firstName" required></div>
                <div><label>Last Name</label><input type="text" name="lastName" required></div>
            </div>
            <div class="row">
                <div><label>Username</label><input type="text" name="username" required></div>
                <div><label>Email</label><input type="email" name="email" required></div>
            </div>
            <div class="row">
                <div><label>Date of Birth</label><input type="date" name="dob" required></div>
                <div>
                    <label>Gender</label>
                    <select name="gender" required>
                        <option value="">Select</option>
                        <option>Male</option>
                        <option>Female</option>
                        <option>Other</option>
                    </select>
                </div>
            </div>
            <div class="row">
                <div><label>Phone Number</label><input type="text" name="number" required></div>
                <div><label>Address</label><input type="text" name="address" required></div>
            </div>
            <label>Password</label>
            <input type="password" name="password" required>

            <button type="submit">Create Account</button>
        </form>
        <div class="footer-text">
            Have an account? <a href="${pageContext.request.contextPath}/login">Sign In</a>
        </div>
    </div>
</main>
</body>
</html>
