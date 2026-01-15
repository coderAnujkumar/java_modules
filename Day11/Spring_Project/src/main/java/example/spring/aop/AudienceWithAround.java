//package example.spring.aop;
//
//import org.aspectj.lang.annotation.After;
//import org.aspectj.lang.annotation.AfterReturning;
//import org.aspectj.lang.annotation.AfterThrowing;
//import org.aspectj.lang.annotation.Aspect;
//import org.aspectj.lang.annotation.Before;
//import org.aspectj.lang.annotation.Pointcut;
//import org.springframework.stereotype.Component;
//
//@Component
//@Aspect // MArks this class as an aspect specific class
//public class AudienceWithAround {
//	@Pointcut("execution(* example.spring.aop.*.perform(..))")
////	@Pointcut("execution(* example.spring.aop.*I*.perform(..))") // Any charecter between *  * use as a pattern check
//	private void myPoinCut() {}
//	@Before("myPoinCut()") // this we call point-cut expresion
//	public void takeSeats() {
//		System.out.println("pls take seats");
//	}
//	@Before("myPoinCut()")
//	public void turnOfMoblie() {
//		System.out.println("pls turn off your moblie");
//	}
//	@AfterReturning("myPoinCut()")
//	public void Clap() {
//		System.out.println("clap clap clap");
//	}
//	@AfterThrowing("myPoinCut()")
//	public void demandForReund() {
//		System.out.println("I want my money back");
//	}
//	@After("myPoinCut()")
//	public void leave() {
//		System.out.println("Bye Bye,Leaving now");
//	}
//
//
//}

// this is done using "around"
package example.spring.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect // MArks this class as an aspect specific class
public class AudienceWithAround {
	@Pointcut("execution(* example.spring.aop.*.perform(..))")
	private void myPoinCut() {}
	
	private void takeSeats() {
		System.out.println("pls take seats.[Around]");
	}
	private void turnOfMoblie() {
		System.out.println("pls turn off your moblie [Around]");
	}
	private void Clap() {
		System.out.println("clap clap clap [Around]");
	}
	private void demandForReund() {
		System.out.println("I want my money back [Around]");
	}
	
	private void leave() {
		System.out.println("Bye Bye,Leaving now [Around]");
	}
	@Around("myPoinCut()")
	public void moniterPerfmance(ProceedingJoinPoint jointPoint) {
		
		try {
			takeSeats();
			turnOfMoblie();
			jointPoint.proceed();
			Clap();
		} catch (Throwable e) {
			// TODO Auto-generated catch block
//			e.printStackTrace();
			demandForReund();
			
		}
		leave();
	}


}

