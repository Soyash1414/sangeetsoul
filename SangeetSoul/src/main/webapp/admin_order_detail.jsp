<%@ page import="java.util.List" %>
<%@ page import="com.sangeetsoul.model.OrderSummary" %>
<%@ page import="com.sangeetsoul.model.OrderItemView" %>
<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Order Details - Admin</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/student_list.css">
</head>
<body>
<%
    OrderSummary order = (OrderSummary) request.getAttribute("order");
    List<OrderItemView> items = (List<OrderItemView>) request.getAttribute("items");
%>
<div class="container">
    <div class="header-flex">
        <h2>Order <span>#<%=order.getOrderId()%></span></h2>
        <div class="stats-badge"><%=order.getStatus()%></div>
    </div>
    <div style="margin-bottom:12px;">
        <a href="${pageContext.request.contextPath}/admin/orders" class="edit-btn">Back</a>
        <a href="${pageContext.request.contextPath}/logout" class="edit-btn" style="margin-left:8px;">Logout</a>
    </div>

    <div class="table-card" style="margin-bottom:12px;">
        <table>
            <thead>
            <tr>
                <th>Customer</th>
                <th>Email</th>
                <th>Date</th>
                <th>Amount</th>
                <th>Method</th>
            </tr>
            </thead>
            <tbody>
            <tr>
                <td class="user-name"><%=order.getCustomerName()%></td>
                <td><%=order.getCustomerEmail()%></td>
                <td><%=order.getOrderDate()%></td>
                <td><%=order.getAmount()%></td>
                <td><%=order.getPaymentMethod()%></td>
            </tr>
            </tbody>
        </table>
    </div>

    <div class="table-card">
        <table>
            <thead>
            <tr>
                <th>Item ID</th>
                <th>Product</th>
                <th>Price</th>
                <th>Qty</th>
                <th>Total</th>
            </tr>
            </thead>
            <tbody>
            <%
                if (items != null && !items.isEmpty()) {
                    for (OrderItemView it : items) {
                        java.math.BigDecimal total = it.getPrice() == null ? null : it.getPrice().multiply(new java.math.BigDecimal(it.getQuantity()));
            %>
            <tr>
                <td>#<%=it.getOrderItemId()%></td>
                <td class="user-name"><%=it.getProductName()%></td>
                <td><%=it.getPrice()%></td>
                <td><span class="program-tag"><%=it.getQuantity()%></span></td>
                <td><%=total%></td>
            </tr>
            <%
                    }
                } else {
            %>
            <tr>
                <td colspan="5" class="empty-state">No order items found.</td>
            </tr>
            <% } %>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>

