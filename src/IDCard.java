// C4 M2
public class IDCard extends Item { // CHANGED: added public

    public IDCard(String name, String location, String details) {
        super(name, location, details);
    }

    @Override
    public String getCategory() {
        return "IDs";
    }
}