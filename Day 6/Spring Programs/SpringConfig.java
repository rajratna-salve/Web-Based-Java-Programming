package example.spring.core;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;


@Configuration    //Marks this class as Configuration class
public class SpringConfig {  
	
	@Bean
	public GreetingService getHelloService() {
		
		return new HelloService();
		
	}
	
	@Bean("user") //Overwriting default ID
	public GreetingService getUserService() {
		
		UserService us =new UserService();
		
		us.setName("Rajesh");
		us.setAge(52);
		
		return us;
		

	}
	
	@Bean("names")

	public List<String> getName() {
	    List<String> allNames =
	        List.of("Raj", "Shreyas", "Rajesh", "Tejas", "Rajratna");

	    return allNames;
	}
	
	@Bean("msg")
	@Lazy   //Marks this bean as LAZY
	public Message getMessage() {
		
		return new Message();
		
	}
	
}
