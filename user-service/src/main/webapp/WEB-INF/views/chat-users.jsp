<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
<title>Chat Users</title>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/style.css">
</head>

<body>

	<div class="navbar">
		<div class="logo">
			Do<img src="<%=request.getContextPath()%>/images/logo1.jpg"
				class="c-icon">onnect
		</div>

		<div class="nav-right">
			<a href="/" class="nav-btn">Home</a> <a href="/questions/my"
				class="nav-btn">My Questions</a> <a href="/answers/my"
				class="nav-btn">My Answers</a> <a href="/chat/users"
				class="nav-btn chat-btn active">Chat</a> <a href="/logout"
				class="nav-btn logout-btn">Logout</a>
		</div>
	</div>

	<h2 class="page-title">Users</h2>

	<div class="user-list-container">

		<table class="styled-table">
			<tr>
				<th>User ID</th>
				<th>Name</th>
				<th>Action</th>
			</tr>

			<c:forEach var="u" items="${users}">
				<c:if test="${u.userId != currentUserId}">
					<tr>
						<td>${u.userId}</td>

						<td>${u.username}</td>

						<td><a class="btn view-btn"
							href="/chat/window?receiverId=${u.userId}"> Chat </a></td>
					</tr>
				</c:if>
			</c:forEach>

		</table>

	</div>

</body>
</html>
