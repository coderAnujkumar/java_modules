package example.spring.core;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.ApplicationContext;
public class SpringAnnotationSimpleExampleMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// This Class loads the bean using Configured using annotaion
		Class<SpringConfig> configClass=SpringConfig.class;
		ApplicationContext context=new AnnotationConfigApplicationContext(configClass);

		Object obj=context.getBean("doWelcome");
		GreetingService gs=(GreetingService)obj;  // manageComponent
		String reply = gs.SayGreeting();
		System.out.println(reply);
		System.out.println("=========");
		obj=context.getBean("helloBean");
		gs=(GreetingService)obj;  // manageComponent
		reply = gs.SayGreeting();
		System.out.println(reply);
	}

}
