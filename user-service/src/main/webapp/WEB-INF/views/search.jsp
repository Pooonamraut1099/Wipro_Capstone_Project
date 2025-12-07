<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
<head>
<title>Search Results</title>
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
			<a href="/" class="nav-btn">Home</a> <a href="/questions/all"
				class="nav-btn">Questions</a> <a href="/questions/my"
				class="nav-btn">My Questions</a> <a href="/logout"
				class="nav-btn logout-btn">Logout</a>
		</div>
	</div>

	<div class="all-questions-container">

		<center>
			<h2 class="page-title">Search Results</h2>
		</center>

		<table class="styled-table">
			<tr>
				<th>Question</th>
				<th>Answer</th>
				<th>Action</th>
			</tr>

			<c:forEach var="q" items="${questions}">

				<c:set var="hasAnswer" value="false" />


				<c:forEach var="a" items="${answers}">
					<c:if test="${a.questionId == q.questionId}">
						<tr>
							<td>${q.title}</td>
							<td>${a.answerText}</td>
							<td><a class="btn view-btn"
								href="/questions/view/${q.questionId}">View</a></td>
						</tr>
						<c:set var="hasAnswer" value="true" />
					</c:if>
				</c:forEach>


				<c:if test="${hasAnswer == false}">
					<tr>
						<td>${q.title}</td>
						<td><i>No answers available</i></td>
						<td><a class="btn view-btn"
							href="/questions/view/${q.questionId}">View</a></td>
					</tr>
				</c:if>

			</c:forEach>
		</table>
</div>

	<div class="footer">© 2025 DoConnect • All rights reserved.</div>

</body>
</html>
