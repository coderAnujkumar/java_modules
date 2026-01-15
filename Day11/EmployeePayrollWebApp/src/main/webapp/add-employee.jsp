<html>
<head><title>Add Employee</title></head>
<body>
<h2>Add Employee</h2>

<form action="addEmployee" method="post">
    ID: <input type="number" name="empId"><br>
    Name: <input type="text" name="name"><br>
    Dept: <input type="text" name="dept"><br>
    Salary: <input type="number" name="salary"><br>
    <input type="submit" value="Add Employee">
</form>

<% 
String status = (String) request.getAttribute("status");
if ("success".equals(status)) { %>
    <p style="color:green;">Employee Added Successfully!</p>
<% } else if ("fail".equals(status)) { %>
    <p style="color:red;">Failed to Add Employee.</p>
<% } %>

<a href="index.jsp">Back</a>

</body>
</html>
