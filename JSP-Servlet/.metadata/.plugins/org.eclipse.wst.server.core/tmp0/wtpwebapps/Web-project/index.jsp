<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
	for (int i = 1; i <= 5; i++) {
	%>

	<h1>hello world</h1>

	<%
	}
	%>

	<%
	int a = 5;
	int b = 10;
	int sum = a + b;
	out.print(sum);
	%>
	<%
	String name = "Ram";
	%>
	<h1>hello world</h1>
	<h1>
		the name is :
		<%=name%></h1>

</body>
</html>