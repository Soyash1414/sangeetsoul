<%@ page import="java.util.List" %>
<%@ page import="com.sangeetsoul.model.OrderSummary" %>
<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Orders - Admin</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/student_list.css">
</head>
<body>
<div class="container">
    <div class="header-flex">
        <h2>Order <span>Tracking</span></h2>
        <div class="stats-badge">Orders</div>
    </div>
    <div style="margin-bottom:12px;">
        <a href="${pageContext.request.contextPath}/admin" class="edit-btn">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin/products" class="edit-btn" style="margin-left:8px;">Products</a>
        <a href="${pageContext.request.contextPath}/admin/categories" class="edit-btn" style="margin-left:8px;">Categories</a>
        <a href="${pageContext.request.contextPath}/admin/users" class="edit-btn" style="margin-left:8px;">Users</a>
        <a href="${pageContext.request.contextPath}/home" class="edit-btn" style="margin-left:8px;">Home</a>
        <a href="${pageContext.request.contextPath}/logout" class="edit-btn" style="margin-left:8px;">Logout</a>
    </div>

    <div class="table-card">
        <table>
            <thead>
            <tr>
                <th>Order ID</th>
                <th>Customer</th>
                <th>Email</th>
                <th>Date</th>
                <th>Status</th>
                <th>Amount</th>
                <th>Method</th>
                <th>View</th>
            </tr>
            </thead>
            <tbody>
            <%
                List<OrderSummary> orders = (List<OrderSummary>) request.getAttribute("orders");
                if (orders != null && !orders.isEmpty()) {
                    for (OrderSummary o : orders) {
            %>
            <tr>
                <td class="user-name">#<%=o.getOrderId()%></td>
                <td><%=o.getCustomerName()%></td>
                <td><%=o.getCustomerEmail()%></td>
                <td><%=o.getOrderDate()%></td>
                <td><span class="program-tag"><%=o.getStatus()%></span></td>
                <td><%=o.getAmount()%></td>
                <td><%=o.getPaymentMethod()%></td>
                <td style="text-align:right;">
                    <a class="edit-btn" href="${pageContext.request.contextPath}/admin/order?id=<%=o.getOrderId()%>">Details</a>
                </td>
            </tr>
            <%
                    }
                } else {
            %>
            <tr>
                <td colspan="8" class="empty-state">No orders found.</td>
            </tr>
            <% } %>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>

