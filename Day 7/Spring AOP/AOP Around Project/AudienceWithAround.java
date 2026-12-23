package example.spring.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect  //Marks this class As an Aspect
public class AudienceWithAround {
	
	@Pointcut("execution(* example.spring.aop.Musician.perform(..))")
	private void myPointCut() {}
	
	private void takeSeat() {
		System.out.println("Please take your Seat with Around");
	}
		
	private void turnOffMobile() {
		System.out.println("Please turn Off your Mobile with Around");
	}
	
	private void clap() {
		System.out.println("clap clap clap with Around");
	}
	
	private void demandForRefund() {
		System.out.println("Please give our Money Back with Around");
	}
		
	private void leave() {
		System.out.println("Bye, Leaving Now with Around");
	}
	@Around("myPointCut()")
	public void monitorPerformance(ProceedingJoinPoint joinPoint){
		
		try {
			takeSeat();
			turnOffMobile();
				joinPoint.proceed();
				clap();
			} catch (Throwable e) {
			
				//e.printStackTrace();
				demandForRefund();
			}
		
			leave();	
		
	}
	
}
