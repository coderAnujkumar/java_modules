package example.spring.core;

public class UserService implements GreetingService {
	private String name;
	private int age;
	@Override
	public String SayGreeting() {
		// TODO Auto-generated method stub
		String greeting ="Hi="+name+" Your Age="+age;
		return greeting;
	}
	public UserService() {}
	
	public UserService(int age, String name) { // this construtor is for unnderstaing for order int 
		super();
		this.age = age;
		this.name = name;
	}
	public UserService(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	

}
