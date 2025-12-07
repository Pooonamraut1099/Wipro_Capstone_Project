<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<html>
<head>
<title>DoConnect Dashboard</title>
<link rel="stylesheet" href="css/style.css">
</head>

<body>

	<div class="navbar">

		<div class="logo">
			<span class="logo-text">Do</span> <img src="images/logo1.jpg"
				class="c-icon"> <span class="logo-text">onnect</span>
		</div>

		<div class="account-dropdown">

			<input type="checkbox" id="acc-toggle">

			<!-- Label acts as button -->
			<label for="acc-toggle" class="nav-btn">Account ▼</label>


			<div class="account-panel">

				<a href="/login">User Login</a> <a href="/register">User
					Register</a>
				<hr>
				<a href="/admin/login">Admin Login</a> <a href="/admin/register">Admin
					Register</a>

			</div>

		</div>


	</div>

	<div class="home-main">
		<h1 class="home-h1">DoConnect</h1>
		<h3>
			A question and answer platform <br /> for all topics
		</h3>

		<a href="/questions/browse" class="browse-btn">Browse Questions</a>
	</div>

	<div class="footer">© 2025 DoConnect • All rights reserved.</div>

</body>
</html>
