package example.Filters;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import java.io.IOException;
import java.time.LocalDateTime;

/**
 * Servlet Filter implementation class TimeStampLoggerFilter
 */

@WebFilter("/hello")
public class TimeStampLoggerFilter extends HttpFilter implements Filter {

	/**
	 * @see Filter#destroy()
	 */
	public void destroy() {
		// TODO Auto-generated method stub
	}

	/**
	 * @see Filter#doFilter(ServletRequest, ServletResponse, FilterChain)
	 */
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		// TODO Auto-generated method stub
		// place your code here
		LocalDateTime requestedAt =LocalDateTime.now();
		System.out.println("Request made at: "+ requestedAt);
		// pass the request along the filter chain
	chain.doFilter(request, response);
		
		//Post Processing
		LocalDateTime respondedAt =LocalDateTime.now();
		System.out.println("Request generated at: "+ respondedAt);
	}

	/**
	 * @see Filter#init(FilterConfig)
	 */
	public void init(FilterConfig fConfig) throws ServletException {
		// TODO Auto-generated method stub
	}

}
