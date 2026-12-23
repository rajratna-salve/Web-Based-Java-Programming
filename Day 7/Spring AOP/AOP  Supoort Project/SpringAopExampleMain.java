package example.spring.aop;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class SpringAopExampleMain {

	public static void main(String[] args) {
		
		ApplicationContext ctx=
				new AnnotationConfigApplicationContext(SpringAopConfig.class);
		
		Musician ms = ctx.getBean(Musician.class);
		ms.perform();
		System.out.println(ms.getClass().getName());
	
		System.out.println("===========================");
	
		Singer sn = ctx.getBean(Singer.class);
		sn.perform();
		System.out.println(sn.getClass().getName());

	}

}
