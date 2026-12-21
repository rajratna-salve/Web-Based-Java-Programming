package example.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

import example.beans.User;
import example.beans.UserValidator;

/**
 * Servlet implementation class UserValidationServlet
 */
@WebServlet("/doCount")
public class CounterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	  response.setContentType("text/html");
	  PrintWriter out=response.getWriter();
	  
	  
	  //Obtainig a Session for the incoming client
	  HttpSession session =request.getSession();
	  String sessionId =session.getId();
	  int hitCount =0;
	  if(session.isNew())
	  {
		  hitCount =1;
	  }
	  else
	  {
		  Object obj =session.getAttribute("countValue");
		  hitCount =(Integer)obj;
		  hitCount++;
	  }
	  session.setAttribute("countValue", hitCount);
	  out.println("<h2>Session Id: "+sessionId +"</h2>");
	  out.println("<h2>Hit Copunt: "+hitCount +"</h2>");
	  request.getRequestDispatcher("counter.html").include(request, response);
	  
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
