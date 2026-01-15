package example.spring.aop;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class SpringAopExampleMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context=new AnnotationConfigApplicationContext(SpringAopConfig.class);
		Musician musicionObj = context.getBean(Musician.class);
		System.out.println("Class Name: "+ musicionObj.getClass());
		musicionObj.perform();
		System.out.println("==========");
		Singer singerObj=context.getBean(Singer.class);
		System.out.println("Class Name: "+ singerObj.getClass());
		singerObj.perform();
		
		
	}

}
