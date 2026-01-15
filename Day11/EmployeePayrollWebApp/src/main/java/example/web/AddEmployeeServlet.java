package example.web;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import example.jdbc.Employee;
import example.jdbc.EmployeeDao;

/**
 * Servlet implementation class AddEmployeeServlet
 */
@WebServlet("/addEmployee")
public class AddEmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	        throws ServletException, IOException {
	    req.getRequestDispatcher("add-employee.jsp").forward(req, resp);
	}
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("empId"));
        String name = req.getParameter("name");
        String dept = req.getParameter("dept");
        double salary = Double.parseDouble(req.getParameter("salary"));

        Employee emp = new Employee(id, name, dept, salary);
        EmployeeDao dao = new EmployeeDao();

        boolean inserted = dao.insert(emp);

        req.setAttribute("status", inserted ? "success" : "fail");

        RequestDispatcher rd = req.getRequestDispatcher("add-employee.jsp");
        rd.forward(req, resp);
    }

}
