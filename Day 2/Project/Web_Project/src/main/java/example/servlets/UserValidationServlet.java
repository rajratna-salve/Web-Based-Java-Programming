package example.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import example.beans.User;
import example.beans.UserValidator;

/**
 * Servlet implementation class UserValidationServlet
 */
@WebServlet("/doValidate")
public class UserValidationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	  response.setContentType("text/html");
	  PrintWriter out=response.getWriter();
	  
	  
	  //Fetching Request Parameter => uid and pwd
	 String userName= request.getParameter("uid");
	 String password= request.getParameter("pwd");
	 
	 //creating an object of user based on Username Nad Password
	 //appUser Just Hold The Data
	 User appUser=new User(userName,password);
	  boolean valid=UserValidator.isValid(appUser);
	  if(valid) {
		  out.println("<h1 style='color:green'>Welcome To Our App</h1>");
	  }else {
		  out.println("<h1 style='color:red'>Soory Access Denied</h1>");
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
