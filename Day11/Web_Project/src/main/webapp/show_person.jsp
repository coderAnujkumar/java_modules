<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%--Pbtaining a bean of type: example.bean.Person with ID:currentPerson from sesssion Scope--%>
	<jsp:useBean id="currentPerson" class="example.bean.Person" scope="session"/>
	
	<%--Retrieving values of thr properties of the bean and displaying them using H@ heading  --%>
	<h2>
		Name:<jsp:getProperty name="currentPerson" property="name"/>
		age:<jsp:getProperty name="currentPerson" property="age"/>
		weight:<jsp:getProperty name="currentPerson" property="weight"/>
	
	</h2>
	
</body>
</html>