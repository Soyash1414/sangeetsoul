<%@ page import="java.util.List" %>
<%@ page import="com.sangeetsoul.model.Category" %>
<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Categories - Admin</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/student_list.css">
</head>
<body>
<div class="container">
    <div class="header-flex">
        <h2>Category <span>Management</span></h2>
        <div class="stats-badge">Categories</div>
    </div>
    <div style="margin-bottom:12px;">
        <a href="${pageContext.request.contextPath}/admin" class="edit-btn">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin/products" class="edit-btn" style="margin-left:8px;">Products</a>
        <a href="${pageContext.request.contextPath}/admin/users" class="edit-btn" style="margin-left:8px;">Users</a>
        <a href="${pageContext.request.contextPath}/admin/orders" class="edit-btn" style="margin-left:8px;">Orders</a>
        <a href="${pageContext.request.contextPath}/logout" class="edit-btn" style="margin-left:8px;">Logout</a>
    </div>

    <div class="table-card" style="margin-bottom:12px;">
        <div style="padding:12px;">
            <form method="post" action="${pageContext.request.contextPath}/admin/categories" style="display:flex; gap:8px;">
                <input name="name" placeholder="New category name" style="flex:1; padding:10px; border-radius:6px; border:1px solid #414141; background:#121212; color:#fff;">
                <button type="submit" class="edit-btn" style="background:transparent;">Add</button>
            </form>
        </div>
    </div>

    <div class="table-card">
        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th style="text-align:right;">Actions</th>
            </tr>
            </thead>
            <tbody>
            <%
                List<Category> categories = (List<Category>) request.getAttribute("categories");
                if (categories != null && !categories.isEmpty()) {
                    for (Category c : categories) {
            %>
            <tr>
                <td>#<%=c.getCategoryId()%></td>
                <td class="user-name"><%=c.getCategoryName()%></td>
                <td style="text-align:right;">
                    <form method="post" action="${pageContext.request.contextPath}/admin/category/delete" style="display:inline;">
                        <input type="hidden" name="id" value="<%=c.getCategoryId()%>">
                        <button type="submit" class="edit-btn" style="background:transparent;">Delete</button>
                    </form>
                </td>
            </tr>
            <%
                    }
                } else {
            %>
            <tr><td colspan="3" class="empty-state">No categories found.</td></tr>
            <% } %>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>

