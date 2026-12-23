package example.spring.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import another.AnotherManagedComponent;
import last.LastManagedComponent;
import last.child.LastChildManagedComponent;

public class PureAnnotationConfigExampleMain {

	public static void main(String[] args) {
	
		ApplicationContext ctx =new AnnotationConfigApplicationContext(SpringPureAnnotationConfig.class);
		
		ManagedComponent mgComp = ctx.getBean(ManagedComponent.class);
		
		mgComp.doWork();
		
		
		AnotherManagedComponent anotherMgComp =
				ctx.getBean(AnotherManagedComponent.class);
		
		anotherMgComp.doWork();
		
		LastManagedComponent lastMgComp =
				ctx.getBean(LastManagedComponent.class);
		
		lastMgComp.doWork();
		
		LastChildManagedComponent lastChMgComp =
				ctx.getBean(LastChildManagedComponent.class);
		lastChMgComp.doWork();
	}

}
