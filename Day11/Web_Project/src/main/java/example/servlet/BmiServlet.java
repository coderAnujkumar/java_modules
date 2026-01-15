package example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class BmiServlet
 */
@WebServlet("/getBmi")
public class BmiServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public BmiServlet() {
        super();
       
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		//obtaining values for 3 request parameter: myname,myWeight,myHeight
		String name=request.getParameter("myName");
		String weight=request.getParameter("myWeight");
		String height=request.getParameter("myHeight");
		float wt=Float.parseFloat(weight);
		float ht=Float.parseFloat(height);
		float htinmte=ht/100.00f;
		float bmi=wt/(htinmte*htinmte);
		String responseText="<h1>Hey"+name+", your BMI is = "+bmi+"</h1>";
		out.println(responseText);
		
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
