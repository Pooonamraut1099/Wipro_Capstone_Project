<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
<title>All Questions</title>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/style.css">

</head>

<body class="all-questions-page">

	<div class="navbar">
		<div class="logo">
			<span class="logo-text">Do</span> <img
				src="<%=request.getContextPath()%>/images/logo1.jpg"
				class="c-icon"> <span class="logo-text">onnect</span>
		</div>

		<div class="nav-right">
			<a href="/" class="nav-btn">Home</a> <a href="/questions/my"
				class="nav-btn">My Questions</a> <a href="/answers/my"
				class="nav-btn">My Answers</a> <a href="/chat/users"
				class="nav-btn chat-btn">Chat</a> <a href="/logout"
				class="nav-btn logout-btn">Logout</a>
		</div>
	</div>

	<div class="all-questions-container">

		<h1 class="page-title" style="color: #1d3557";>All Questions</h1>
		<form action="/search" method="get" class="search-box">
			<input type="text" name="text" class="search-input"
				placeholder="Search questions or answers..." required>
			<button type="submit" class="search-btn">Search</button>
		</form>

		<table class="styled-table">
			<tr>
				<th>ID</th>
				<th>Title</th>
				<th>Description</th>
				<th>Status</th>
				<th>Action</th>
			</tr>

			<c:forEach var="q" items="${questions}">
				<tr>
					<td>${q.questionId}</td>
					<td>${q.title}</td>
					<td>${q.description}</td>

					<td><span
						class="status
                        ${q.status == 'APPROVED' ? 'approved' : ''}
                        ${q.status == 'PENDING' ? 'pending' : ''}
                        ${q.status == 'REJECTED' ? 'rejected' : ''}">
							${q.status} </span></td>

					<td class="actions"><a class="btn view-btn"
						href="/questions/view/${q.questionId}">View</a> <a
						class="btn answer-btn"
						href="<%= request.getContextPath() %>/answers/add?questionId=${q.questionId}">Answer</a>


					</td>
				</tr>
			</c:forEach>
		</table>

		<div class="ask-new">
			<a href="/questions/ask" class="ask-new-link">+ Ask New Question</a>
		</div>

	</div>

	<div class="footer">© 2025 DoConnect • All rights reserved.</div>

</body>
</html>
