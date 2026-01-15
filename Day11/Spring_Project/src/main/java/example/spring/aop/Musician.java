package example.spring.aop;

import org.springframework.stereotype.Component;

@Component
public class Musician {
	public void perform() {
		// TODO Auto-generated method stub
		System.out.println("Playing gutiar.....");
//		throw new RuntimeException();
	}
	

}
