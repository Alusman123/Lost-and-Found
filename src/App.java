import java.util.ArrayList;
import java.util.Scanner;

// LOST AND FOUND | C = commit, M = member | Order: C1-3 (M1), C4-6 (M2), C7-9 (M3)

// ===== MEMBER 1 =====

// C1 M1 | Handouts 07 Abstract Classes, 08 Interfaces (implements)
abstract class Item implements Claimable {

	// 02 Static: one shared copy
	private static int itemCount = 0;

	// 05 Encapsulation: private fields
	private int id;
	private String name;
	private String location;
	private String details;
	private boolean claimed;

	// 04 Constructors: overloading + this() chaining
	public Item(String name) {
		this(name, "Unknown", "None");
	}

	public Item(String name, String location, String details) {
		this.id = ++itemCount;
		this.name = name;
		this.location = location;
		this.details = details;
		this.claimed = false;
	}

	// 07 Abstract Classes: abstract method
	public abstract String getCategory();

	// 05 Encapsulation: getters and setter
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	@Override
	public boolean isClaimed() {
		return claimed;
	}

	@Override
	public void setClaimed(boolean claimed) {
		this.claimed = claimed;
	}

	// C2 M1 | 02 Static: static method
	public static int getItemCount() {
		return itemCount;
	}

	// C2 M1 | 01 Designing Methods
	public void displayInfo() {
		System.out.println("--------------------------");
		System.out.println("Item ID  : " + id);
		System.out.println("Category : " + getCategory());
		System.out.println("Name     : " + name);
		System.out.println("Location : " + location);
		System.out.println("Details  : " + details);
		System.out.println("--------------------------");
	}

	// C3 M1 | 03 Method Overloading
	public void displayInfo(int number) {
		System.out.println(number + ". " + name);
	}
}

// ===== MAIN CLASS =====
// C1 M1: starter main only prints "Lost and Found system ready."

public class Main {

	private static final Scanner scanner = new Scanner(System.in);

	// 09 Polymorphism: upcasting (list of Item holds Clothes, Gadget, etc.)
	private static final ArrayList<Item> inventory = new ArrayList<>();
