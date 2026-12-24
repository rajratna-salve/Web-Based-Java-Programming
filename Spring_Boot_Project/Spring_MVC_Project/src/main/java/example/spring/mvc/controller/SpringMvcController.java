package example.spring.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import example.spring.mvc.model.User;
import example.spring.mvc.model.UserValidator;
import jakarta.servlet.http.HttpServletRequest;

@Controller
@SessionAttributes({"loggedInUser"})
public class SpringMvcController {
	
	@RequestMapping("/greet")
	public String getGreetingPage() {
		
		System.out.println("Request Received...");
		
		return "greeting";   //Returning view name
		
	}

	
	@RequestMapping("/login")
	public String getLoginPage() {

		
		return "signIn";   //Returning view name
		
	}
	
	/*@RequestMapping(value = "/doValidate", method = RequestMethod.POST)
	public String getResultPage(HttpServletRequest request) {
		
		String result = "failure";
		
		
		 String userName= request.getParameter("uid");
		 String password= request.getParameter("pwd");
		 
	
		 User appUser=new User(userName,password);
		  boolean valid=UserValidator.isValid(appUser);
		  
		  if(valid)
			  result = "success";
		
		//User, UserValidator
		return result;   //Returning view name
		
	}*/
	
	
	/*@RequestMapping(value = "/doValidate", method = RequestMethod.POST)
	public String getResultPage(
			
			@RequestParam ("uid" ) String userName , 
			@RequestParam ("pwd" ) String password) {
		
		String result = "failure";
		
		 
	
		 User appUser=new User(userName,password);
		  boolean valid=UserValidator.isValid(appUser);
		  
		  if(valid)
			  result = "success";
		
		//User, UserValidator
		return result;   //Returning view name
		
	}*/
	
	
	@RequestMapping(value = "/doValidate", method = RequestMethod.POST)
	public String getResultPage(
			
			@RequestParam ("uid" ) String userName , 
			@RequestParam ("pwd" ) String password,
			Model dataModel
			) {
		
		String result = "failure";
		
		 
	
		 User appUser=new User(userName,password);
		  boolean valid=UserValidator.isValid(appUser);
		  
		  if(valid) {
			  result = "success";
			  dataModel.addAttribute("loggedInUser", userName);
		  }
		//User, UserValidator
		return result;   //Returning view name
		
	}
	
	
}
