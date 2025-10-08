public class Dog extends Animal {
	private String breed;

	public Dog() {
		breed = "Kampung";
	}

	public Dog(String nm, int ag, String br) {
		super.setName(nm);
		super.setAge(ag);
		breed = br;
	}

	public String getBreed() {
		return breed;
	}

	public void setBreed(String br) {
		breed = br;
	}

	@Override
	public void makeSound() {
		System.out.println("Wauf wauf");
	}

}