package example.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import example.jdbc.*;
/**
 * Servlet implementation class SearchStudentServlet
 */
@WebServlet("/doserch")
public class SearchStudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
		String student_id=request.getParameter("studentId");
		int studentId=Integer.parseInt(student_id);
//		searching for a student against the ID using DAO Layer
		DaoInterface<Student,Integer> daoRef=new StudentDao();
		Student foundStudent=daoRef.getOne(studentId);
		
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		RequestDispatcher dispatcher =null;
		if(foundStudent!=null) {
			//send this Student to the next servlet: DisplayStudentServlet (doDisplay
			//out.println("<h2>student not found</h2>")
			//obtaining RequestDispatcher for the next servlet:doDisplay
			dispatcher=request.getRequestDispatcher("doDisplay");
			request.setAttribute("currentStudent", foundStudent);
			dispatcher.forward(request, response);
			out.println("<h2>Student Found</h1>");
		}
		else
			out.println("Student not found");
			dispatcher=request.getRequestDispatcher("search_student.html");
			dispatcher.include(request, response);
			
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
