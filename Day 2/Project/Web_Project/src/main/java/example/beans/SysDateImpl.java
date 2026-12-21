package example.beans;

import java.io.IOException;
import java.time.LocalDate;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.tagext.TagSupport;

public class SysDateImpl extends TagSupport{
	@Override
	public int doStartTag() throws JspException{
		return EVAL_BODY_INCLUDE;  //SKIP_BODY
		
	}
	@Override
	public int doEndTag() throws JspException {
		LocalDate today =LocalDate.now();
		
		JspWriter out= pageContext.getOut();
		
		String content =
				"<h1 style= 'color:red;font-family:arial'>"+today+"</h1>";
				
		try {
			out.print(content);
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		return EVAL_PAGE;
		
	}

}
