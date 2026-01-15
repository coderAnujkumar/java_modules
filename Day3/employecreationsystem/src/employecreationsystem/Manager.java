package employecreationsystem;

public class Manager extends Employees {
	private int incentives;

	public Manager(String name, double basicSalary, int incentives) {
		super(name, basicSalary);
		this.incentives = incentives;
	}
	
	public double calculatorSalary() {
		return getBasicSalary()+incentives;
	}
	void showDetails() {
		super.showDetails();
		System.out.println(incentives);
	}
}
