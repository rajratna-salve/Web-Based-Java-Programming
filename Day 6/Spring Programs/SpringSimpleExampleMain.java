package example.spring.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

public class SpringSimpleExampleMain {

	public static void main(String[] args) {
		
		String filePath ="./src/main/resources/spring-config.xml";
		
		ApplicationContext ctx =
				new FileSystemXmlApplicationContext(filePath);
		
		Object obj = ctx.getBean("myBean");
		
		GreetingService gs = (GreetingService)obj;
		
		String reply = gs.sayGreeting();
		
		System.out.println(reply);
		
		System.out.println("=================================================================");
		
		GreetingService anotherGs = new HelloService();
		
		String anotherReply = anotherGs.sayGreeting();
		
		System.out.println(anotherReply);
	}

}
