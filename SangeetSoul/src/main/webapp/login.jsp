<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - SangeetSoul</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/login.css">
</head>
<body>
<header class="topbar">
    <div class="brand">SangeetSoul</div>
    <nav>
        <a href="${pageContext.request.contextPath}/home">Home</a>
        <a href="${pageContext.request.contextPath}/register">Register</a>
    </nav>
</header>

<main class="layout">
    <section class="hero">
        <h1>Welcome back to SangeetSoul</h1>
       
        <ul>
            <li>30-day money-back promise</li>
            <li>Secure checkout and account safety</li>
            <li>Fast support for musicians</li>
        </ul>
    </section>

    <section class="form-card">
        <h2>Login</h2>
        <% if (request.getAttribute("error") != null) { %>
            <div class="error-box"><%=request.getAttribute("error")%></div>
        <% } %>
        <% if (request.getAttribute("success") != null) { %>
            <div class="ok-box"><%=request.getAttribute("success")%></div>
        <% } %>
        <form action="${pageContext.request.contextPath}/login" method="post">
            <label>Username</label>
            <input type="text" name="username" required>

            <label>Password</label>
            <input type="password" name="password" required>

            <button type="submit">Sign In</button>
        </form>
        <p class="foot-note">No account? <a href="${pageContext.request.contextPath}/register">Create one</a></p>
    </section>
</main>
</body>
</html>
