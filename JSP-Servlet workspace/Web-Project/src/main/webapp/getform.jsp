<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Details are here</title>
</head>
<body>

	<div align="left">
		<h1>Details for Registration user are :-</h1>

	</div>




	<div align="center">
		<%
		String firstname = request.getParameter("firstName");
		String lastname = request.getParameter("lastName");
		String login = request.getParameter("login");
		String password = request.getParameter("password");
		String dob = request.getParameter("dob");
		%>
		<h1><%=firstname%></h1>
		<h1><%=lastname%></h1>
		<h1><%=login%></h1>
		<h1><%=password%></h1>
		<h1><%=dob%></h1>



	</div>
</body>
</html>