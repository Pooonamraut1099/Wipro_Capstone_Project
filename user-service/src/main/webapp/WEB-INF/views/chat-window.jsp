<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
<title>Chat</title>

<script
	src="https://cdnjs.cloudflare.com/ajax/libs/sockjs-client/1.5.1/sockjs.min.js"></script>
<script
	src="https://cdnjs.cloudflare.com/ajax/libs/stomp.js/2.3.3/stomp.min.js"></script>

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
			<a href="/" class="nav-btn">Home</a> <a href="/chat/users"
				class="nav-btn chat-btn active">Back</a>
		</div>
	</div>

	<div class="chat-container">

		<h3>Chat with User ${receiverId}</h3>

		<div id="chatBox" class="chat-box">

			<c:forEach items="${history}" var="msg">
				<div class="${msg.senderId == senderId ? 'sent' : 'received'}">
					${msg.message}</div>
			</c:forEach>

		</div>

		<div class="chat-input-area">
			<input type="text" id="msgInput" placeholder="Type a message..."
				class="chat-input">
			<button onclick="sendMessage()" class="send-btn">Send</button>
		</div>

	</div>

	<script>
		var senderId = $
		{
			senderId
		};
		var receiverId = $
		{
			receiverId
		};

		var socket = new SockJS("http://localhost:8086/chat-websocket");

		var stompClient = Stomp.over(socket);

		stompClient.connect({}, function() {
			stompClient.subscribe("/topic/messages/" + senderId, function(
					message) {
				var msgObj = JSON.parse(message.body);
				showMessage(msgObj.message, "received");
			});
		});

		function sendMessage() {
			let msg = document.getElementById("msgInput").value;

			if (msg.trim() === "")
				return;

			stompClient.send("/app/sendMessage", {}, JSON.stringify({
				senderId : senderId,
				receiverId : receiverId,
				message : msg
			}));

			showMessage(msg, "sent");
			document.getElementById("msgInput").value = "";
		}

		function showMessage(msg, type) {
			let box = document.getElementById("chatBox");

			let div = document.createElement("div");
			div.className = type;
			div.innerHTML = msg;

			box.appendChild(div);
			box.scrollTop = box.scrollHeight;
		}
	</script>

</body>
</html>
