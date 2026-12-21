package example.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import example.beans.DaoInterface;
import example.beans.Department;
import example.beans.DepartmentDao;

/**
 * Servlet implementation class UserValidationServlet
 */
@WebServlet("/doSearchDept")
public class SearchDeptServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		//Fetching Request Parameters
		String dept_no = request.getParameter("deptNo");
	    int deptNo = Integer.parseInt(dept_no);
	    
	    DaoInterface<Department, Integer> daoRef = new DepartmentDao();
	    Department foundDept = daoRef.getById(deptNo);
	    RequestDispatcher dispatcher = null ;
	    if(foundDept !=null) {//if Found then go to ShowDeptServlet
	    	dispatcher = request.getRequestDispatcher("doShowDept");
	    	request.setAttribute("found_dept", foundDept);
	    	dispatcher.forward(request, response);
	    }
	    else {//if not found then go to SearchDept.html
	    	request.getRequestDispatcher("searchDept.html");
	    	out.println("<h2>Department not found, try again!! </h2>");
	    	dispatcher.include(request, response);
	    }
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}