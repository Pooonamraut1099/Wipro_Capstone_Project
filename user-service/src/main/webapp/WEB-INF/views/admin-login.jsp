<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
<title>Admin Login</title>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/style.css">
</head>

<body class="admin-login-page">

	<div class="navbar">
		<div class="logo">
			<span class="logo-text">Do</span> <img
				src="<%=request.getContextPath()%>/images/logo1.jpg"
				class="c-icon"> <span class="logo-text">onnect</span>
		</div>

		<div class="nav-right">
			<a href="/" class="back-home">← Back to Home</a>
		</div>
	</div>

	<div class="admin-login-container">

		<h1 class="page-title">Admin Login</h1>

		<c:if test="${not empty error}">
			<p class="error-msg">${error}</p>
		</c:if>

		<div class="form-box">
			<form action="/admin/login" method="post">

				<label>Username</label> <input type="text" name="username" required />

				<label>Password</label> <input type="password" name="password"
					required />

				<button type="submit" class="primary-btn">Login</button>
			</form>
		</div>
	</div>

	<div class="footer">© 2025 DoConnect • All rights reserved.</div>

</body>
</html>
