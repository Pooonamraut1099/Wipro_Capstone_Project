<%@ page contentType="text/html;charset=UTF-8" language="java"%>

<html>
<head>
<title>Add Answer</title>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/style.css">
</head>

<body class="add-answer-page">

	<div class="navbar">
		<div class="logo">
			<span class="logo-text">Do</span> <img
				src="<%=request.getContextPath()%>/images/logo1.jpg" class="c-icon">
			<span class="logo-text">onnect</span>
		</div>

		<div class="nav-right">
			<a href="/questions/view/${questionId}" class="nav-btn">← Back to
				Question</a> <a href="/" class="nav-btn">Home</a> <a href="/logout"
				class="nav-btn logout-btn">Logout</a>

		</div>
	</div>

	<div class="add-answer-container">

		<h1 class="page-title">Add Your Answer</h1>

		<div class="add-answer-form-box">

			<form action="<%=request.getContextPath()%>/answers/add"
				method="post">

				<input type="hidden" name="questionId" value="${questionId}" /> <label>Your
					Answer</label>
				<textarea name="answerText" rows="5" required></textarea>

				<label>Image URL (optional)</label> <input type="text"
					name="imageUrl" />

				<button type="submit" class="primary-btn">Submit Answer</button>
			</form>

		</div>

	</div>

	<div class="footer">© 2025 DoConnect • All rights reserved.</div>

</body>
</html>
