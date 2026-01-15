<%@ page language="java" contentType="text/html; charset=UTF-8" session="true" %>
<%@ page import="jakarta.servlet.http.HttpSession" %>
<%
    // Get the session (implicit "session" object is available because session="true")
    // But we show checking with getSession(false) to avoid creating new session
    HttpSession s = request.getSession(false);

    if (s == null || s.getAttribute("username") == null) {
        // No session or user attribute → redirect back to login
        response.sendRedirect("index.html");
        return;
    }

    String username = (String) s.getAttribute("username");
%>

<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Welcome</title>
</head>
<body>

  <%-- include header (server-side include) --%>
  <jsp:include page="header.jsp" />

  <h2>Welcome, <%= username %>!</h2>

  <p>This page shows session usage. Your session will expire after
     <%= s.getMaxInactiveInterval() %> seconds of inactivity.</p>

  <p>Try to open <a href="welcome.jsp">welcome.jsp</a> again or use the Logout link.</p>

  <%-- include footer --%>
  <jsp:include page="footer.jsp" />

</body>
</html>
