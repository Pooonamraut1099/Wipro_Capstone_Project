<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>


<html>
<head>
<title>My Answers</title>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/style.css">
</head>

<body class="my-questions-page">

	<div class="navbar">
		<div class="logo">
			<span class="logo-text">Do</span> <img
				src="<%=request.getContextPath()%>/images/logo1.jpg"
				class="c-icon"> <span class="logo-text">onnect</span>
		</div>

		<div class="nav-right">
			<a href="/" class="nav-btn">Home</a> <a href="/questions/all"
				class="nav-btn">All Questions</a> <a href="/logout"
				class="nav-btn logout-btn">Logout</a>
		</div>
	</div>

	<div class="my-questions-container">

		<h1 class="page-title">My Answers</h1>

		<form action="/search" method="get" class="search-box">
			<input type="text" name="text" class="search-input"
				placeholder="Search questions or answers..." required>
			<button type="submit" class="search-btn">Search</button>
		</form>

		<table class="styled-table">
			<tr>
				<th>Answer ID</th>
				<th>Question ID</th>
				<th>Answer</th>
				<th>Status</th>
				<th>Actions</th>
			</tr>

			<c:forEach var="a" items="${answers}">
				<tr>
					<td>${a.answerId}</td>
					<td>${a.questionId}</td>

					<td><c:choose>
							<c:when test="${fn:length(a.answerText) > 60}">
                            ${fn:substring(a.answerText, 0, 60)}...
                        </c:when>
							<c:otherwise>
                            ${a.answerText}
                        </c:otherwise>
						</c:choose></td>

					<td><span
						class="status
                        ${a.status == 'APPROVED' ? 'approved' : ''}
                        ${a.status == 'PENDING' ? 'pending' : ''}
                        ${a.status == 'REJECTED' ? 'rejected' : ''}">
							${a.status} </span></td>

					<td><a class="btn view-btn"
						href="/questions/view/${a.questionId}"> View Question </a></td>
				</tr>
			</c:forEach>
		</table>
		</div>
	<div class="footer">© 2025 DoConnect • All rights reserved.</div>

</body>
</html>
