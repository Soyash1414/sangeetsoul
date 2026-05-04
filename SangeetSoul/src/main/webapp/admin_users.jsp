<%@ page import="java.util.List" %>
<%@ page import="com.sangeetsoul.model.User" %>
<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Users - Admin</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/student_list.css">
</head>
<body>
<div class="container">
    <div class="header-flex">
        <h2>User <span>Management</span></h2>
        <div class="stats-badge">Users</div>
    </div>
    <div style="margin-bottom:12px;">
        <a href="${pageContext.request.contextPath}/admin" class="edit-btn">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin/products" class="edit-btn" style="margin-left:8px;">Products</a>
        <a href="${pageContext.request.contextPath}/admin/categories" class="edit-btn" style="margin-left:8px;">Categories</a>
        <a href="${pageContext.request.contextPath}/admin/orders" class="edit-btn" style="margin-left:8px;">Orders</a>
        <a href="${pageContext.request.contextPath}/logout" class="edit-btn" style="margin-left:8px;">Logout</a>
    </div>

    <div class="table-card">
        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Username</th>
                <th>Email</th>
                <th>Phone</th>
                <th style="text-align:right;">Actions</th>
            </tr>
            </thead>
            <tbody>
            <%
                List<User> users = (List<User>) request.getAttribute("users");
                if (users != null && !users.isEmpty()) {
                    for (User u : users) {
            %>
            <tr>
                <td>#<%=u.getUserId()%></td>
                <td class="user-name"><%=u.getFirstName()%> <%=u.getLastName()%></td>
                <td class="user-handle">@<%=u.getUsername()%></td>
                <td><%=u.getEmail()%></td>
                <td><%=u.getNumber()%></td>
                <td style="text-align:right;">
                    <form method="post" action="${pageContext.request.contextPath}/admin/user/delete" style="display:inline;">
                        <input type="hidden" name="id" value="<%=u.getUserId()%>">
                        <button type="submit" class="edit-btn" style="background:transparent;">Delete</button>
                    </form>
                </td>
            </tr>
            <%
                    }
                } else {
            %>
            <tr><td colspan="6" class="empty-state">No users found.</td></tr>
            <% } %>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>

