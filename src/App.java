import java.util.ArrayList;
import java.util.Scanner;

// LOST AND FOUND | C = commit, M = member | Order: C1-3 (M1), C4-6 (M2), C7-9 (M3)

// ===== MAIN CLASS =====

// C1 M1: starter main only prints "Lost and Found system ready."

public class App {

    private static final Scanner scanner = new Scanner(System.in);

    // 09 Polymorphism: upcasting (list of Item holds Clothes, Gadget, etc.)
    private static final ArrayList<Item> inventory = new ArrayList<>();

    // ===== MEMBER 3 | 01 Designing Methods, 02 Static, 03 Method Overloading =====

    // C7 | M3
    // Menu Loop and Input Helpers

    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            System.out.println("\n=== LOST AND FOUND ===");
            System.out.println("1 - Insert");
            System.out.println("2 - Retrieve");
            System.out.println("3 - End");

            int choice = readInt("Enter choice: ", 1, 3);

            switch (choice) {
                case 1 -> insertItem();
                case 2 -> retrieveItem();
                default -> running = false;
            }
        }

        System.out.println("Total items recorded: " + Item.getItemCount());
    }

    // C7 M3 | Input helper
    private static int readInt(String prompt, int min, int max) {

        while (true) {

            System.out.print(prompt);

            try {
                int value = Integer.parseInt(scanner.nextLine().trim());

                if (value >= min && value <= max) {
                    return value;
                }

            } catch (NumberFormatException e) {
                // not a number, ask again
            }

            System.out.println(
                "Please enter a number from " + min + " to " + max + "."
            );
        }
    }

    // C7 M3 | Input helper
    private static String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    // ===== C8 M3 | Working Insert | 08 Interfaces, 09 Polymorphism =====

    private static void insertItem() {

        if (inventory.size() >= Claimable.MAX_ITEMS) {
            System.out.println("The list is full.");
            return;
        }

        int category = chooseCategory();

        String name = readText("Item name: ");
        String location = readText("Where was it found? ");
        String details = readText("Details (color, brand, owner, etc.): ");

        // 09 Polymorphism: Upcasting
        Item item = switch (category) {
            case 1 -> new Clothes(name, location, details);
            case 2 -> new IDCard(name, location, details);
            case 3 -> new SchoolSupply(name, location, details);
            case 4 -> new Gadget(name, location, details);
            default -> new OtherItem(name, location, details);
        };

        inventory.add(item);

        System.out.println("Item saved! ID: " + item.getId());

        if (askPickup("Turn over the item to the Lost and Found Office now?")) {
            System.out.println("Proceed to the Lost and Found Office.");
        }
    }

    // C8 M3 | Category helper
    private static int chooseCategory() {

        System.out.println(
            "Categories: 1 - Clothes, 2 - IDs, "
            + "3 - School Supplies, 4 - Gadget, 5 - Others"
        );

        return readInt("Enter category: ", 1, 5);
    }

    // C8 M3 | Boolean helper
    private static boolean askPickup(String question) {

        System.out.println(question + " 1 - Yes, 2 - No");

        return readInt("Enter choice: ", 1, 2) == 1;
    }

    // ===== C9 M3 | Working Retrieve | 03 Method Overloading, 05 Encapsulation, 09 Polymorphism =====

    private static void retrieveItem() {

        int category = chooseCategory();

        String categoryName = getCategoryName(category);

        ArrayList<Item> matches = new ArrayList<>();

        for (int i = 0; i < inventory.size(); i++) {

            Item current = inventory.get(i);

            if (current.getCategory().equals(categoryName)
                    && !current.isClaimed()) {
                matches.add(current);
            }
        }

        if (matches.isEmpty()) {

            System.out.println(
                "No items found under " + categoryName + "."
            );

            return;
        }

        for (int i = 0; i < matches.size(); i++) {
            matches.get(i).displayInfo(i + 1);
        }

        int picked = readInt(
            "Select item number: ", 1, matches.size()
        );

        Item selected = matches.get(picked - 1);

        selected.displayInfo();

        // 09 Polymorphism: Downcasting
        if (selected instanceof Gadget g) {
            g.showTip();
        }

        if (askPickup("Will you pick up this item?")) {

            selected.setClaimed(true);

            System.out.println("Proceed to the Lost and Found Office.");
        }
    }

    // C9 M3 | Category name helper
    private static String getCategoryName(int category) {

        String[] names = {
            "Clothes",
            "IDs",
            "School Supplies",
            "Gadget",
            "Others"
        };

        return names[category - 1];
    }
}
