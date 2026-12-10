// C1 M1 | Handouts 07 Abstract Classes, 08 Interfaces (implements)
public abstract class Item implements Claimable { // CHANGED: added public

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

