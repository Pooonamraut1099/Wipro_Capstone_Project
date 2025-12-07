<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
<title>Pending Questions</title>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/style.css">
</head>

<body class="pending-questions-page">

	<div class="navbar">
		<div class="logo">
			<span class="logo-text">Do</span> <img
				src="<%=request.getContextPath()%>/images/logo1.jpg"
				class="c-icon"> <span class="logo-text">onnect</span>
		</div>

		<div class="nav-right">
			<a href="/admin/dashboard" class="nav-btn">Dashboard</a> <a
				href="/admin/users" class="nav-btn">Users</a> <a href="/logout"
				class="nav-btn logout-btn">Logout</a>
		</div>
	</div>

	<div class="pending-container">

		<h1 class="page-title">Pending Questions</h1>

		<c:if test="${empty questions}">
			<p class="no-data">No pending questions.</p>
		</c:if>

		<c:if test="${not empty questions}">
			<table class="styled-table">
				<thead>
					<tr>
						<th>ID</th>
						<th>Title</th>
						<th>Description</th>
						<th>Actions</th>
					</tr>
				</thead>

				<tbody>
					<c:forEach var="q" items="${questions}">
						<tr>
							<td>${q.questionId}</td>
							<td>${q.title}</td>
							<td>${q.description}</td>

							<td class="actions-column"><a class="action-btn approve"
								href="/admin/questions/approve/${q.questionId}"> Approve </a> <a
								class="action-btn reject"
								href="/admin/questions/reject/${q.questionId}"> Reject </a> <a
								class="action-btn delete"
								href="/admin/questions/delete/${q.questionId}"
								onclick="return confirm('Are you sure you want to delete this question permanently?');">
									Delete </a></td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</c:if>

		<div class="back-btn-box">
			<a href="/admin/dashboard" class="back-btn">← Back to Dashboard</a>
		</div>

	</div>

	<div class="footer">© 2025 DoConnect • All rights reserved.</div>

</body>
</html>
