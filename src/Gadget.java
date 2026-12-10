// C6 M2
public class Gadget extends Item { // CHANGED: added public

    public Gadget(String name, String location, String details) {
        super(name, location, details);
    }

    @Override
    public String getCategory() {
        return "Gadget";
    }

    // C6 M2 | only Gadget has this (used for downcasting)
    public void showTip() {
        System.out.println("Tip: bring a receipt or serial number as proof of ownership.");
    }
}


