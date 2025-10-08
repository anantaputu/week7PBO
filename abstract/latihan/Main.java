public class Main {
	public static void main(String[] args) {
		Manager manager = new Manager("Ananta", 10000);
		Staff staff = new Staff("Sugiartha", 1000);

		System.out.println(manager.calculateBonus());
		System.out.println(staff.calculateBonus());
	}
}