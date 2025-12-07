<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
<title>Pending Answers</title>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/style.css">
</head>

<body class="pending-answers-page">

	<div class="navbar">
		<div class="logo">
			<span class="logo-text">Do</span> <img
				src="<%=request.getContextPath()%>/images/logo1.jpg"
				class="c-icon"> <span class="logo-text">onnect</span>
		</div>

		<div class="nav-right">
			<a href="/admin/dashboard" class="nav-btn">Dashboard</a> <a
				href="/admin/pending-questions" class="nav-btn">Questions</a> <a
				href="/admin/users" class="nav-btn">Users</a> <a href="/logout"
				class="nav-btn logout-btn">Logout</a>
		</div>
	</div>

	<div class="pending-container">

		<h1 class="page-title">Pending Answers</h1>

		<c:if test="${empty answers}">
			<p class="no-data">No pending answers.</p>
		</c:if>

		<c:if test="${not empty answers}">
			<table class="styled-table">
				<thead>
					<tr>
						<th>ID</th>
						<th>Question ID</th>
						<th>Answer</th>
						<th>Actions</th>
					</tr>
				</thead>

				<tbody>
					<c:forEach var="a" items="${answers}">
						<tr>
							<td>${a.answerId}</td>
							<td>${a.questionId}</td>
							<td>${a.answerText}</td>

							<td class="actions-column"><a class="action-btn approve"
								href="/admin/answers/approve/${a.answerId}"> Approve </a> <a
								class="action-btn reject"
								href="/admin/answers/reject/${a.answerId}"> Reject </a></td>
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
