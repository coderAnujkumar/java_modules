package example.spring.aop;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

//@Component
//@Aspect // MArks this class as an aspect specific class
public class Audience {
	@Pointcut("execution(* example.spring.aop.*.perform(..))")
//	@Pointcut("execution(* example.spring.aop.*I*.perform(..))") // Any charecter between *  * use as a pattern check
	private void myPoinCut() {}
	@Before("myPoinCut()") // this we call point-cut expresion
	public void takeSeats() {
		System.out.println("pls take seats");
	}
	@Before("myPoinCut()")
	public void turnOfMoblie() {
		System.out.println("pls turn off your moblie");
	}
	@AfterReturning("myPoinCut()")
	public void Clap() {
		System.out.println("clap clap clap");
	}
	@AfterThrowing("myPoinCut()")
	public void demandForReund() {
		System.out.println("I want my money back");
	}
	@After("myPoinCut()")
	public void leave() {
		System.out.println("Bye Bye,Leaving now");
	}


}
