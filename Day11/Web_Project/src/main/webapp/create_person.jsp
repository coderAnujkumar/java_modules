<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%--Instantiation of java Bean: Person From package:Example.bean and putting it into SESSION Scope --%>

<jsp:useBean id="currentPerson" class="example.bean.Person" scope="session"></jsp:useBean>
<%-- Assigning Values to all the Property of the beans --%>
<jsp:setProperty property="*" name="currentPerson"/>
<h2 >Added a new Person Please <a href="show_person.jsp">Click here</a>to view the</h2>
</body>
</html>