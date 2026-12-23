package example.spring.aop;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect  //Marks this class As an Aspect
public class Audience {
	
	@Pointcut("execution(* example.spring.aop.Musician.perform(..))")
	private void myPointCut() {}
	
	@Before("myPointCut()")
	public void takeSeat() {
		System.out.println("Please take your Seat");
	}
	
	@Before("myPointCut()")
	public void turnOffMobile() {
		System.out.println("Please turn Off your Mobile.");
	}
	
	@AfterReturning("myPointCut()")
	public void clap() {
		System.out.println("clap clap clap");
	}
	
	@AfterThrowing("myPointCut()")
	public void demandForRefund() {
		System.out.println("Please give our Money Back");
	}
	
	@After("myPointCut()")
	public void leave() {
		System.out.println("Bye, Leaving Now");
	}
	

}
