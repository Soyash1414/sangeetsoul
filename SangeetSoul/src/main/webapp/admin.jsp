<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/student_list.css">
    <style>
        .cards { display:grid; grid-template-columns: repeat(auto-fit, minmax(220px, 1fr)); gap:12px; margin-top:12px; }
        .stat { background:#191919; border:1px solid #333; border-radius:10px; padding:16px; }
        .stat .label { color:#aaa; font-size:12px; text-transform:uppercase; letter-spacing:0.05em; }
        .stat .value { color:#fff; font-size:28px; font-weight:700; margin-top:6px; }
        .stat .hint { color:#ffb066; font-size:13px; margin-top:6px; }
    </style>
</head>
<body>
<div class="container">
    <div class="header-flex">
        <h2>Admin <span>Dashboard</span></h2>
        <div class="stats-badge">Overview</div>
    </div>
    <div style="margin-bottom:12px;">
        <a href="${pageContext.request.contextPath}/admin" class="edit-btn">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin/products" class="edit-btn" style="margin-left:8px;">Products</a>
        <a href="${pageContext.request.contextPath}/admin/categories" class="edit-btn" style="margin-left:8px;">Categories</a>
        <a href="${pageContext.request.contextPath}/admin/users" class="edit-btn" style="margin-left:8px;">Users</a>
        <a href="${pageContext.request.contextPath}/admin/orders" class="edit-btn" style="margin-left:8px;">Orders</a>
        <a href="${pageContext.request.contextPath}/home" class="edit-btn" style="margin-left:8px;">Home</a>
        <a href="${pageContext.request.contextPath}/logout" class="edit-btn" style="margin-left:8px;">Logout</a>
    </div>

    <div class="cards">
        <div class="stat">
            <div class="label">Total Users</div>
            <div class="value"><%=request.getAttribute("totalUsers")%></div>
            <div class="hint">User management</div>
        </div>
        <div class="stat">
            <div class="label">Total Products</div>
            <div class="value"><%=request.getAttribute("totalProducts")%></div>
            <div class="hint">Product management</div>
        </div>
        <div class="stat">
            <div class="label">Total Categories</div>
            <div class="value"><%=request.getAttribute("totalCategories")%></div>
            <div class="hint">Category management</div>
        </div>
        <div class="stat">
            <div class="label">Total Orders</div>
            <div class="value"><%=request.getAttribute("totalOrders")%></div>
            <div class="hint">Order tracking</div>
        </div>
    </div>
</div>
</body>
</html>
