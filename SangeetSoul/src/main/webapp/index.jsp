<%@ page contentType="text/html; charset=UTF-8" %>
<%
    String userName = null;
    jakarta.servlet.http.Cookie[] cookies = request.getCookies();
    if (cookies != null) {
        for (jakarta.servlet.http.Cookie c : cookies) {
            if ("user_name".equals(c.getName())) {
                userName = c.getValue();
                break;
            }
        }
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>SangeetSoul</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head>
<body>
<div class="top">
    <div class="brand">SangeetSoul</div>
    <div>
        <a href="<%=request.getContextPath()%>/logout">Logout</a>
    </div>
</div>
<div class="categories">
    <span class="cat-pill">Guitars</span><span class="cat-pill">Drums</span><span class="cat-pill">Keys</span>
    <span class="cat-pill">Studio</span><span class="cat-pill">PA</span><span class="cat-pill">Lighting</span>
    <span class="cat-pill">DJ</span><span class="cat-pill">Microphones</span>
</div>

<div class="container">
    <div class="hero">
        <h1>Welcome to SangeetSoul</h1>
        <p>Welcome <%= (userName == null ? "" : userName) %>. Explore instruments, studio gear, and live sound tools.</p>
    </div>
    <div class="cards">
        <div class="product"><h4>Focusrite Scarlett 2i2</h4><div class="price">$175</div></div>
        <div class="product"><h4>Shure SM58</h4><div class="price">$111</div></div>
        <div class="product"><h4>Yamaha P-525</h4><div class="price">$1,550</div></div>
        <div class="product"><h4>Boss Katana 50</h4><div class="price">$295</div></div>
    </div>
    <div class="footer">30 Day Money Back | 3 Year Warranty | SangeetSoul Music Store</div>
</div>
</body>
</html>
