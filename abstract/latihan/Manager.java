public class Manager extends Employ {
	public Manager(String name, int salary) {
		super.name = name;
		super.salary = salary;
	}

	public int calculateBonus(){
		return super.salary + 100;
	}
}