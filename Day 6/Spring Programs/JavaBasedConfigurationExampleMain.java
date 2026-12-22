package example.spring.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class JavaBasedConfigurationExampleMain {

	public static void main(String[] args) {
	
		ApplicationContext ctx = 
				new AnnotationConfigApplicationContext(SpringConfig.class);
		
		GreetingService gs =(GreetingService) ctx.getBean("getHelloService");
		
		String reply =gs.sayGreeting();
		
		System.out.println(reply);

	}

}
