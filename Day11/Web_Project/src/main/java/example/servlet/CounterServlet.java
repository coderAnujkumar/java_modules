package example.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class CounterServlet
 */
@WebServlet("/doCount")
public class CounterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		//obtaind the session for the current client (user);
		HttpSession session=request.getSession();
		int countvalue=0;
		
		// checking session is newly created or not..
		
		if(session.isNew()) {
			countvalue=1;
			
		}
		else {
			//obtaining the prev
			Object obj= session.getAttribute("CurrentCount");
			Integer prviousCount=(Integer)obj;
			countvalue=prviousCount+1;
		}
		// attaching the countValue to the Session
		session.setAttribute("CurrentCount", countvalue);
		//Displaying count value using the respomse 
		out.println("<h2> Hit count"+countvalue+"</h2>");
		RequestDispatcher dispatcher =request.getRequestDispatcher("Counter.html");
		dispatcher.include(request,response);
				
	}
	
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
