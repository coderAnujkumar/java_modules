package com.example.servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet {
 private static final long serialVesionUID=1L;
private static final String DEMO_USER="student";
private static final String DEMO_PASSWORD="student@1234";
@Override
protected void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException{
	String username=request.getParameter("UserName");
	String password=request.getParameter("Password");
	
	if(username==null||password==null||username.isBlank()||password.isBlank()) {
		request.setAttribute("errorMessage", "Username or password cannot be empty.");
		RequestDispatcher rd=request.getRequestDispatcher("error.jsp");
		rd.forward(request, response);
		return;
	}
	if (DEMO_USER.equals(username) && DEMO_PASSWORD.equals(password)) 
 {
		HttpSession session = request.getSession(); // creates if not exists
        session.setAttribute("username", username);
        // set session timeout (seconds) e.g., 5 minutes = 300s
        session.setMaxInactiveInterval(300);
        RequestDispatcher rd = request.getRequestDispatcher("welcome.jsp");
        rd.forward(request, response);
       
	}
	else {
		request.setAttribute("errorMessage","Intervalid username And Password");
        RequestDispatcher rd = request.getRequestDispatcher("error.jsp");
        rd.forward(request, response);
	}
}
	@Override
	protected void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException ,IOException {
		response.sendRedirect("index.html");
	}
		

}
