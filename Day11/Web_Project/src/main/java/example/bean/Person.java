package example.bean;

public class Person {
	private String name;
	private int age;
	private float weight;
	public Person() {
		
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name=name;
	}
	public int getage() {
		System.out.println("Getting age");
		return age;
	}
	public void setage(int age) {
		System.out.println("Setting Age");
		this.age=age;
	}
	public float getWeight() {
		return weight;
	}
	public void setweight(float weight) {
		this.weight=weight;
	}
}
