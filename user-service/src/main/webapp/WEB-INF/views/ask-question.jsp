<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
<title>Ask Question</title>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/style.css">
</head>

<body class="ask-question-page">

	<div class="navbar">
		<div class="logo">
			<span class="logo-text">Do</span> <img
				src="<%=request.getContextPath()%>/images/logo1.jpg"
				class="c-icon"> <span class="logo-text">onnect</span>
		</div>

		<div class="nav-right">
			<a href="/questions/my" class="nav-btn">My Questions</a> <a
				href="/logout" class="nav-btn">Logout</a>
		</div>
	</div>

	<div class="ask-container">

		<h1 class="page-title">Ask a Question</h1>

		<div class="ask-form-box">

			<form action="/questions/ask" method="post">

				<label>Title</label> <input type="text" name="title" required /> <label>Description</label>
				<textarea name="description" rows="5" required></textarea>

				<label>Image URL (optional)</label> <input type="text"
					name="imageUrl" />

				<button type="submit" class="primary-btn">Submit Question</button>
			</form>

			<p class="ask-footer">
				<a href="/questions/all">← View All Questions</a>
			</p>
		</div>

	</div>

	<div class="footer">© 2025 DoConnect • All rights reserved.</div>

</body>
</html>
