package example.spring.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

public class SpringSimpleExampleMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//This class loads a bean from Spring's configuration unit and performs operation using that bean.
		String configFilePath = "./src/main/resources/spring-config.xml";
		ApplicationContext context = new FileSystemXmlApplicationContext(configFilePath);
		
		
		Object obj=context.getBean("myBean");
		GreetingService gs=(GreetingService)obj;  // manageComponent
		String reply = gs.SayGreeting();
		System.out.println(reply);
		
		
		
		System.out.println("==========");
		obj=context.getBean("UserBean");
		gs=(GreetingService)obj;  // manageComponent
		reply = gs.SayGreeting();
		System.out.println(reply);
		
		
		System.out.println("==========");
		obj=context.getBean("UserBean2");
		gs=(GreetingService)obj;  // manageComponent
		reply = gs.SayGreeting();
		System.out.println(reply);
		System.out.println("==========");
		
	}

}
