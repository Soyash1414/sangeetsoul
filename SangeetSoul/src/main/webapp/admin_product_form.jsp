<%@ page import="java.util.List" %>
<%@ page import="com.sangeetsoul.model.Category" %>
<%@ page import="com.sangeetsoul.model.Product" %>
<%@ page contentType="text/html; charset=UTF-8" %>
<%
    Product p = (Product) request.getAttribute("product");
    List<Category> categories = (List<Category>) request.getAttribute("categories");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><%= (p != null ? "Edit Product" : "Add Product") %></title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/register.css">
</head>
<body>
<header class="topbar">
    <div class="brand">SangeetSoul</div>
    <nav>
        <a href="${pageContext.request.contextPath}/admin/products">Back</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </nav>
</header>

<main class="register-wrap">
    <div class="register-card">
        <h2><%= (p != null ? "Edit Product" : "Add Product") %></h2>
        <% if (request.getAttribute("error") != null) { %>
        <div class="error-box"><%=request.getAttribute("error")%></div>
        <% } %>

        <form method="post" action="${pageContext.request.contextPath}/admin/product">
            <% if (p != null) { %>
            <input type="hidden" name="id" value="<%=p.getProductId()%>">
            <% } %>
            <label>Name</label>
            <input type="text" name="name" required value="<%= (p==null?\"\":p.getName()) %>">

            <div class="row">
                <div>
                    <label>Price</label>
                    <input type="text" name="price" required value="<%= (p==null||p.getPrice()==null?\"\":p.getPrice()) %>">
                </div>
                <div>
                    <label>Stock</label>
                    <input type="number" name="stock" required value="<%= (p==null?0:p.getStock()) %>">
                </div>
            </div>

            <label>Category</label>
            <select name="categoryId" required>
                <option value="">Select</option>
                <%
                    if (categories != null) {
                        for (Category c : categories) {
                            boolean selected = (p != null && c.getCategoryId() == p.getCategoryId());
                %>
                <option value="<%=c.getCategoryId()%>" <%= (selected ? "selected" : "") %>><%=c.getCategoryName()%></option>
                <%
                        }
                    }
                %>
            </select>

            <button type="submit">Save</button>
        </form>
    </div>
</main>
</body>
</html>

