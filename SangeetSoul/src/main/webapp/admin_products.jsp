<%@ page import="java.util.List" %>
<%@ page import="com.sangeetsoul.model.Product" %>
<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Products - Admin</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/student_list.css">
</head>
<body>
<div class="container">
    <div class="header-flex">
        <h2>Product <span>Management</span></h2>
        <div class="stats-badge">Products</div>
    </div>
    <div style="margin-bottom:12px;">
        <a href="${pageContext.request.contextPath}/admin" class="edit-btn">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin/product" class="edit-btn" style="margin-left:8px;">Add Product</a>
        <a href="${pageContext.request.contextPath}/admin/categories" class="edit-btn" style="margin-left:8px;">Categories</a>
        <a href="${pageContext.request.contextPath}/admin/users" class="edit-btn" style="margin-left:8px;">Users</a>
        <a href="${pageContext.request.contextPath}/admin/orders" class="edit-btn" style="margin-left:8px;">Orders</a>
        <a href="${pageContext.request.contextPath}/logout" class="edit-btn" style="margin-left:8px;">Logout</a>
    </div>

    <div class="table-card">
        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Category</th>
                <th>Price</th>
                <th>Stock</th>
                <th style="text-align:right;">Actions</th>
            </tr>
            </thead>
            <tbody>
            <%
                List<Product> products = (List<Product>) request.getAttribute("products");
                if (products != null && !products.isEmpty()) {
                    for (Product p : products) {
            %>
            <tr>
                <td>#<%=p.getProductId()%></td>
                <td class="user-name"><%=p.getName()%></td>
                <td><span class="program-tag"><%=p.getCategoryName()%></span></td>
                <td><%=p.getPrice()%></td>
                <td><%=p.getStock()%></td>
                <td style="text-align:right;">
                    <a class="edit-btn" href="${pageContext.request.contextPath}/admin/product?id=<%=p.getProductId()%>">Edit</a>
                    <form method="post" action="${pageContext.request.contextPath}/admin/product/delete" style="display:inline;">
                        <input type="hidden" name="id" value="<%=p.getProductId()%>">
                        <button type="submit" class="edit-btn" style="margin-left:8px; background:transparent;">Delete</button>
                    </form>
                </td>
            </tr>
            <%
                    }
                } else {
            %>
            <tr><td colspan="6" class="empty-state">No products found.</td></tr>
            <% } %>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>

