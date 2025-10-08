public class Main {
	public static void main(String[] args) {
		Animal animal = new Animal("Bird", 100);
		Dog dog = new Dog("Merry", 10, "Kaukasus");

		System.out.println(animal.getName());
		System.out.println(animal.getAge());
		animal.makeSound();

		System.out.println(dog.getName());
		System.out.println(dog.getAge());
		System.out.println(dog.getBreed());
		dog.makeSound();

	}
}