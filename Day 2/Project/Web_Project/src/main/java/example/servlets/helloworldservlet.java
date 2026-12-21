package example.servlets;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class helloworldservlet
 */
@WebServlet(name = "myhelloworldservlet", urlPatterns = { "/hello" })
public class helloworldservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	public void init() {
		System.out.println("Initializaing Recived...");
	}
	
	public void destroy() {
		System.out.println("Destroy Mehod...");
	}
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	System.out.println("Requeste Recived...");
	
	ServletContext ctx = getServletContext();
	Object slogan =ctx.getAttribute("slogan");
	
	
	String contentType="text/html";//MIMe:Multi-purpose Internet Mail Extension
	response.setContentType(contentType);//when request send to server that time server send response can be in text/html
	String responseText="<h1 style='color:red'>Hello World From Servlet</h1>";
	PrintWriter out=response.getWriter();
	out.println(responseText);
	out.println("<h2>Our Slogan: "+slogan +"</h2>");
	
	
	
	}

}
