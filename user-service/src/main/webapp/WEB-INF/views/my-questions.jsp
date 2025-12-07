<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
<title>My Questions</title>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/style.css">
</head>

<body class="my-questions-page">

	<div class="navbar">
		<div class="logo">
			<span class="logo-text">Do</span> <img
				src="<%=request.getContextPath()%>/images/logo1.jpg" class="c-icon">
			<span class="logo-text">onnect</span>
		</div>

		<div class="nav-right">
			<a href="/" class="nav-btn">Home</a> <a href="/answers/my"
				class="nav-btn">My Answers</a> <a href="/questions/ask"
				class="nav-btn">Ask Question</a> <a href="/logout"
				class="nav-btn logout-btn">Logout</a>

		</div>
	</div>

	<div class="my-questions-container">

		<h1 class="page-title">My Questions</h1>
		<form action="/search" method="get" class="search-box">
			<input type="text" name="text" class="search-input"
				placeholder="Search questions or answers..." required>
			<button type="submit" class="search-btn">Search</button>
		</form>
		<table class="styled-table">
			<tr>
				<th>ID</th>
				<th>Title</th>
				<th>Status</th>
				<th>Actions</th>
			</tr>

			<c:forEach var="q" items="${questions}">
				<tr>
					<td>${q.questionId}</td>
					<td>${q.title}</td>

					<td><span
						class="status
                        ${q.status == 'APPROVED' ? 'approved' : ''}
                        ${q.status == 'PENDING' ? 'pending' : ''}
                        ${q.status == 'REJECTED' ? 'rejected' : ''}">
							${q.status} </span></td>

					<td><a class="btn view-btn"
						href="/questions/view/${q.questionId}">View</a> <a
						class="btn delete-btn" href="/questions/delete/${q.questionId}"
						onclick="return confirm('Are you sure you want to delete this question?');">
							Delete </a></td>
				</tr>
			</c:forEach>
		</table>

	</div>

	<div class="footer">© 2025 DoConnect • All rights reserved.</div>

</body>
</html>
