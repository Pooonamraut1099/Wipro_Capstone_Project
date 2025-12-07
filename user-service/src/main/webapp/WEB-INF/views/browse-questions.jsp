<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
<title>Browse Questions</title>
<link rel="stylesheet" href="../css/style.css">
</head>

<body>

	<div class="navbar">
		<div class="logo">
			<span class="logo-text">Do</span> <img
				src="<%=request.getContextPath()%>/images/logo1.jpg" class="c-icon">
			<span class="logo-text">onnect</span>
		</div>

		<div class="nav-right1">
			<a href="/" class="back-home"> ← Back to Home </a>
		</div>
	</div>

	<div class="browse-main">
		<h1>Browse Questions</h1>

		<table class="questions-table">
			<tr>
				<th>Question</th>
				<th>Asked By</th>
				<th>Date</th>
			</tr>

			<c:forEach var="q" items="${questions}">
				<tr>
					<td>${q.title}</td>
					<td>${q.askedBy}</td>
					<td>${q.createdAt}</td>
				</tr>
			</c:forEach>

		</table>
	</div>

	<div class="footer">© 2025 DoConnect • All rights reserved.</div>

</body>
</html>
