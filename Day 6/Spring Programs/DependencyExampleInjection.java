package example.spring.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DependencyExampleInjection {

	public static void main(String[] args) {
		
		ApplicationContext ctx =new ClassPathXmlApplicationContext("spring-config.xml");
		
		GreetingService gs1 =(GreetingService) ctx.getBean("userService1");
		GreetingService gs2 =(GreetingService) ctx.getBean("userService2");
		
		String reply1 =gs1.sayGreeting();
		String reply2 =gs2.sayGreeting();
		
		System.out.println(reply1);
		System.out.println(reply2);
	}

}
