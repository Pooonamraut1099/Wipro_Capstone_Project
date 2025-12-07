<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
<title>Manage Users</title>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/style.css">
</head>

<body class="manage-users-page">

	<div class="navbar">
		<div class="logo">
			<span class="logo-text">Do</span> <img
				src="<%=request.getContextPath()%>/images/logo1.jpg"
				class="c-icon"> <span class="logo-text">onnect</span>
		</div>

		<div class="nav-right">
			<a href="/admin/dashboard" class="nav-btn">Dashboard</a> <a
				href="/admin/pending-questions" class="nav-btn">Pending
				Questions</a> <a href="/admin/pending-answers" class="nav-btn">Pending
				Answers</a> <a href="/logout" class="nav-btn logout-btn">Logout</a>
		</div>
	</div>

	<div class="users-container">

		<h1 class="page-title">Manage Users</h1>

		<table class="styled-table">
			<thead>
				<tr>
					<th>User ID</th>
					<th>Name</th>
					<th>Username</th>
					<th>Email</th>
					<th>Status</th>
					<th>Action</th>
				</tr>
			</thead>

			<tbody>
				<c:forEach var="u" items="${users}">
					<tr>
						<td>${u.userId}</td>
						<td>${u.firstName}${u.lastName}</td>
						<td>${u.username}</td>
						<td>${u.email}</td>

						<td><span
							class="status-pill 
                        ${u.status == 'ACTIVE' ? 'active-pill' : 'inactive-pill'}">
								${u.status} </span></td>

						<td class="actions-column"><c:choose>
								<c:when test="${u.status == 'ACTIVE'}">
									<a href="/admin/users/deactivate/${u.userId}"
										class="user-action-btn deactivate"
										onclick="return confirm('Deactivate this user?');">
										Deactivate </a>
								</c:when>

								<c:otherwise>
									<a href="/admin/users/activate/${u.userId}"
										class="user-action-btn activate"
										onclick="return confirm('Activate this user?');"> Activate
									</a>
								</c:otherwise>
							</c:choose></td>
					</tr>
				</c:forEach>
			</tbody>
		</table>

		<div class="back-btn-box">
			<a href="/admin/dashboard" class="back-btn">← Back to Dashboard</a>
		</div>

	</div>

	<div class="footer">© 2025 DoConnect • All rights reserved.</div>

</body>
</html>
