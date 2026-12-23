package example.spring.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class BeanWiringExampleMain {

	public static void main(String[] args) {

		ApplicationContext ctx =new AnnotationConfigApplicationContext(SpringBeanWiringConfig.class);
		
		Object obj =  ctx.getBean("borrower");
		
		System.out.println(obj);
		

	}

}
