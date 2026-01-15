package com.student;
import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")   // URL pattern 
//This is an annotation that tells the web server:
//"When a user visits /register, run this Servlet class."
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    //You are overriding a method that already exists in the parent class (HttpServlet).
    
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // 1. Read form data
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String course = req.getParameter("course");

        // 2. Set response type
        res.setContentType("text/html");

        // 3. Write output to browser
        PrintWriter out = res.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Registration Result</title></head><body>");
        out.println("<h2>Registered Successfully!</h2>");
        out.println("<p><b>Name:</b> " + name + "</p>");
        out.println("<p><b>Email:</b> " + email + "</p>");
        out.println("<p><b>Course:</b> " + course + "</p>");
        out.println("</body></html>");

        out.close();
    }
}
