<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<html>
<head>
<title>Question Details</title>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/style.css">

<style>
.main-card {
	background: #fff;
	padding: 25px;
	border-radius: 8px;
	margin: 20px auto;
	width: 85%;
	box-shadow: 0 0 10px rgba(0, 0, 0, 0.08);
}

.section-title {
	font-size: 28px;
	font-weight: bold;
	color: #005bbb;
	text-align: center;
	margin-bottom: 20px;
}

.answer-box {
	padding: 15px;
	background: #f5f7ff;
	border-radius: 6px;
	margin-bottom: 20px;
}

.like-btn {
	padding: 6px 16px;
	background: #007bff;
	color: white;
	border: none;
	border-radius: 5px;
	cursor: pointer;
	margin-bottom: 8px;
}

.comment-box {
	padding: 10px;
	background: white;
	border-radius: 5px;
	border: 1px solid #ddd;
	margin-bottom: 6px;
	position: relative;
}

.delete-comment-btn {
	position: absolute;
	right: 8px;
	top: 8px;
	background: none;
	border: none;
	color: red;
	font-size: 18px;
	cursor: pointer;
}

.comment-toggle-btn {
	background: #28a745;
	color: white;
	padding: 5px 12px;
	border: none;
	border-radius: 5px;
	cursor: pointer;
	margin-top: 10px;
}

.comment-input-area {
	display: none;
	margin-top: 8px;
}

textarea {
	width: 100%;
	height: 60px;
	padding: 8px;
	border-radius: 5px;
	border: 1px solid #ccc;
}

.submit-comment-btn {
	background: #005bbb;
	color: white;
	padding: 6px 14px;
	border: none;
	border-radius: 5px;
	cursor: pointer;
	margin-top: 5px;
}

th {
	background: #005bbb;
	color: white;
	padding: 12px;
}

td {
	padding: 12px;
	vertical-align: top;
}
</style>

<script>
        function toggleComment(id) {
            let box = document.getElementById("commentBox-" + id);
            box.style.display = box.style.display === "none" ? "block" : "none";
        }
    </script>

</head>

<body>

	<div class="navbar">
		<div class="logo">
			<span class="logo-text">Do</span> <img
				src="<%=request.getContextPath()%>/images/logo1.jpg" class="c-icon">
			<span class="logo-text">onnect</span>
		</div>
		<div class="nav-right">

			<a href="/questions/all" class="nav-btn">All Questions</a> <a
				href="/answers/my" class="nav-btn">My Answers</a> <a
				href="/questions/my" class="nav-btn">My Questions</a> <a
				href="/logout" class="nav-btn logout-btn">Logout</a>
		</div>
	</div>

	<div class="main-card">

		<h2 class="page-title">Question Details</h2>

		<form action="/search" method="get" class="search-box"
			style="text-align: center; margin-bottom: 20px;">
			<input type="text" name="text" class="search-input"
				placeholder="Search questions or answers..." required>
			<button type="submit" class="search-btn">Search</button>
		</form>

		<table border="0" width="100%">
			<tr>
				<th>Asked By</th>
				<th>Title</th>
				<th>Description</th>
				<th>Answers</th>
			</tr>

			<tr>
				<td rowspan="${fn:length(answers)==0?1:fn:length(answers)}">User
					ID: ${question.askedBy}</td>
				<td rowspan="${fn:length(answers)==0?1:fn:length(answers)}">${question.title}</td>
				<td rowspan="${fn:length(answers)==0?1:fn:length(answers)}">${question.description}</td>

				<td><c:choose>
						<c:when test="${not empty answers}">

							<div class="answer-box">

								<p>${answers[0].answerText}</p>

								<form method="post" action="/answers/like">
									<input type="hidden" name="answerId"
										value="${answers[0].answerId}">
									<button class="like-btn">👍 Like (${answers[0].likes})</button>
								</form>

								<h4>Comments:</h4>

								<c:forEach var="cm" items="${answers[0].comments}">
									<div class="comment-box">
										<b>User ${cm.userId}:</b> ${cm.commentText}

										<form action="/comments/delete" method="post">
											<input type="hidden" name="commentId" value="${cm.id}">
											<input type="hidden" name="answerId"
												value="${answers[0].answerId}">
											<button class="delete-comment-btn">❌</button>
										</form>
									</div>
								</c:forEach>

								<button class="comment-toggle-btn"
									onclick="toggleComment(${answers[0].answerId})">💬
									Comment</button>

								<div id="commentBox-${answers[0].answerId}"
									class="comment-input-area">
									<form method="post" action="/answers/comment">
										<input type="hidden" name="answerId"
											value="${answers[0].answerId}">
										<textarea name="commentText"></textarea>
										<button class="submit-comment-btn">Submit</button>
									</form>
								</div>

							</div>

						</c:when>

						<c:otherwise>No answers yet.</c:otherwise>
					</c:choose></td>
			</tr>


			<c:forEach var="a" items="${answers}" begin="1">
				<tr>
					<td>
						<div class="answer-box">
							<p>${a.answerText}</p>

							<form method="post" action="/answers/like">
								<input type="hidden" name="answerId" value="${a.answerId}">
								<button class="like-btn">👍 Like (${a.likes})</button>
							</form>

							<h4>Comments:</h4>

							<c:forEach var="cm" items="${a.comments}">
								<div class="comment-box">
									<b>User ${cm.userId}:</b> ${cm.commentText}

									<form action="/comments/delete" method="post">
										<input type="hidden" name="commentId" value="${cm.id}">
										<input type="hidden" name="answerId" value="${a.answerId}">
										<button class="delete-comment-btn">❌</button>
									</form>
								</div>
							</c:forEach>

							<button class="comment-toggle-btn"
								onclick="toggleComment(${a.answerId})">💬 Comment</button>

							<div id="commentBox-${a.answerId}" class="comment-input-area">
								<form method="post" action="/answers/comment">
									<input type="hidden" name="answerId" value="${a.answerId}">
									<textarea name="commentText"></textarea>
									<button class="submit-comment-btn">Submit</button>
								</form>
							</div>

						</div>
					</td>
				</tr>
			</c:forEach>

		</table>

		<br /> <a href="/answers/add?questionId=${question.questionId}"
			class="btn add-btn">Add Answer</a> <a href="/questions/all"
			class="btn back-btn">Back to Questions</a>

	</div>

</body>
</html>
