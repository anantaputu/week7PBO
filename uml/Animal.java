public class Animal {
	private String name;
	private int age;

	public Animal() {
		name = "Default name";
		age = 0;
	}

	public Animal(String nm, int ag) {
		name = nm;
		age = ag;
	}

	public String getName() {
		return name;
	}

	public void setName(String nm) {
		name = nm;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int ag) {
		age = ag;
	}

	public void makeSound() {
		System.out.println("Suara binatang");
	}
}
