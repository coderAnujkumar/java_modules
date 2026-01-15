<html>
<head><title>Employee List</title></head>
<body>

<h2>All Employees</h2>

<table border="1" cellpadding="5">
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Dept</th>
    <th>Salary</th>
</tr>

<%
    java.util.List<example.jdbc.Employee> list =
        (java.util.List<example.jdbc.Employee>) request.getAttribute("list");

    if (list != null) {
        for (example.jdbc.Employee e : list) {
%>
            <tr>
                <td><%= e.getEmpId() %></td>
                <td><%= e.getName() %></td>
                <td><%= e.getDept() %></td>
                <td><%= e.getSalary() %></td>
            </tr>
<%
        }
    }
%>

</table>

<br><a href="index.jsp">Back</a>

</body>
</html>
