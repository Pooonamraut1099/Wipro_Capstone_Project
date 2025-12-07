<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>User Registration</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>

<body>

<div class="navbar">
    <div class="logo">
        <span class="logo-text">Do</span>
        <img src="<%= request.getContextPath() %>/images/logo1.jpg" class="c-icon">
        <span class="logo-text">onnect</span>
    </div>
    <div class="nav-right">
        <a href="/" class="back-home">
            ← Back to Home
        </a>
    </div>
</div>

<div class="signup-container">

    <div class="form-page">
        <h1 class="page-title">Sign Up</h1>

        <c:if test="${not empty error}">
            <p class="error-msg">${error}</p>
        </c:if>

        <div class="form-box">

            <form action="/users/register" method="post">

                <label>First Name</label>
                <input type="text" name="firstName" required/>

                <label>Last Name</label>
                <input type="text" name="lastName" required/>

                <label>Username</label>
                <input type="text" name="username" required/>

                <label>Password</label>
                <input type="password" name="password" required/>

                <label>Email</label>
                <input type="email" name="email" required/>

                <label>Mobile Number</label>
                <input type="text" name="mobileNo" required/>

                <button type="submit" class="primary-btn">Register</button>
            </form>

            <p class="form-footer">
                Already have an account? 
                <a href="/login">Login here</a>
            </p>

        </div>
    </div>
</div>

<div class="footer">
    © 2025 DoConnect • All rights reserved.
</div>

</body>
</html>
