package example.spring.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class BeanLoadingExampleMain {

	public static void main(String[] args) {
		
		ApplicationContext ctx =
				new AnnotationConfigApplicationContext(SpringConfig.class);

		//ctx.getBean("msg");

	}

}
