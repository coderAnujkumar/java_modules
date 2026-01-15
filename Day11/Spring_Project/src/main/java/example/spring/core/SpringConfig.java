package example.spring.core;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration // marks this class as a configuration unit
public class SpringConfig {
	// this class is meant for declaring Bean or Config Beans or Configuring beans
	//Defining a bean of type WelcomeService
	
	
	// we can do this in this way or in other way 
//	public WelcomeService doWelcome() {
//		WelcomeService ws=new WelcomeService();
//		return ws;
//	}
	@Bean // markws this method has a Bean Declaration  method
	public GreetingService doWelcome() {
		GreetingService ws=new WelcomeService();
		return ws;
	}
	@Bean("helloBean")// OverRide the default Id and making it as helloBean 
	public GreetingService doHello() {
		GreetingService ws=new HelloService();
		return ws;
	}
}
