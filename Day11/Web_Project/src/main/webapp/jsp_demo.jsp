<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.time.LocalDate , java.time.LocalTime"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Welcome to the demo of tags</h1>
	<%--Include the resource; background.html --%>
	<%@ include file="background.html" %>
	<%-- Declaring some variable and defining some method --%>
	<%!int num=15;
	public String sayWelcome(String name){
		
		return "Welcome " + name;
	}
	%>
	<%-- Accessing the variable and method  --%>
	<h2>Square of <%=num %> is <%=(num * num) %></h2>
	<h2>Reply from method is  <%=sayWelcome("Anuj") %></h2>
	<%--Display hello Message 5 times using h2 heading --%>
	<% 
	for(int i=1;i<=5;i++){
	%>
	<h2>Hello</h2>
	<%
	}
	%>
	
	<%--Displaying system date and time --%>
	<%
	LocalDate today=LocalDate.now();
	LocalTime now=LocalTime.now();
	
	%>
	<h2> todays's date is<%=today %></h2>
	<h2> current time is <%=now %></h2>
	
</body>
</html>