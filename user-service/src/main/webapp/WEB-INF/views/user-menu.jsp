<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>User Options</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>

<body>

<div class="navbar">
    <div class="logo"><a href="/" title="Click here to go to home page">DoConnect</a></div>

    <div class="nav-links">
        <a href="/login">Login</a>
    </div>
</div>

<div class="main-content">
    <h1 class="user-heading">User Section</h1>

    <table class="options-table">
        <tr>
            <td><a href="/register">User Registration</a></td>
            <td><a href="/login">User Login</a></td>
        </tr>
    </table>

    <div class="back-link">
        <a href="/">← Back to Home</a>
    </div>
</div>

</body>
</html>
