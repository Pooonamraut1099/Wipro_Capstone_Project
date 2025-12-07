<%@ page contentType="text/html;charset=UTF-8" language="java"%>

<html>
<head>
<title>Admin Dashboard</title>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/style.css">
</head>

<body class="admin-dashboard-page">

	<div class="navbar">
		<div class="logo">
			<span class="logo-text">Do</span> <img
				src="<%=request.getContextPath()%>/images/logo1.jpg" class="c-icon">
			<span class="logo-text">onnect</span>
		</div>

		<div class="nav-right">
			<a href="/logout" class="nav-btn logout-btn">Logout</a>
		</div>
	</div>

	<div class="admin-dashboard-container">

		<h1 class="page-title">Admin Dashboard</h1>
		<p class="sub-title">Manage Platform</p>

		<div class="admin-card-container">

			<a href="/admin/pending-questions" class="admin-card">
				<h3>Pending Questions</h3>
				<p>Review & Approve Questions</p>
			</a> <a href="/admin/pending-answers" class="admin-card">
				<h3>Pending Answers</h3>
				<p>Approve or Reject Answers</p>
			</a> <a href="/admin/users" class="admin-card">
				<h3>Manage Users</h3>
				<p>View, Update & Block Users</p>
			</a>

		</div>

	</div>
	<%
	String token = (String) session.getAttribute("jwtToken");
	%>

	<script>
    console.log("JWT Token From Session: ", "<%=token%>
		");
	</script>

	<div class="footer">© 2025 DoConnect • All rights reserved.</div>

</body>
</html>
