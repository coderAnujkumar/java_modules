<%@ page language="java" contentType="text/html; charset=UTF-8" isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Error</title>
</head>
<body>
  <h2>Oops! Something went wrong.</h2>

  <p style="color:red;">
    <!-- show forwarded errorMessage if available -->
    <%
      String msg = (String) request.getAttribute("errorMessage");
      if (msg != null) {
        out.print(msg);
      } 
      else if (exception != null) {
        out.print("Exception: " + exception.getMessage());
      } 
      else {
        out.print("Unknown error.");
      }
    %>
  </p>

  <p><a href="index.html">Back to Login</a></p>
</body>
</html>
