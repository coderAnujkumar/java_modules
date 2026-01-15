package example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class GreetingServlet
 */
@WebServlet(name = "myGreetingServlet", urlPatterns = { "/doGreet" })
public class GreetingServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	@Override
	public void init()
	{
		System.out.println("Inside Init()");
	}
	@Override
	public void destroy() {
		System.out.println("inside destroy()");
	}
	@Override
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// when a request is made to ther servlet,this doGet() method is invoked
		// It providea logic for handling the request;
		System.out.println("Request received");
		response.setContentType("text/html");  // MIME->multiperpose internet mail Extention EX text.html
		String responseText="<h1 style='color:red'> Count down start 10...9...8...7...6...5...4...3...2...1...Nare Takdir........</h1>";
		PrintWriter out=response.getWriter();
		out.println(responseText);
	}

}
