// C5 M2
public class OtherItem extends Item { // CHANGED: added public

    public OtherItem(String name, String location, String details) {
        super(name, location, details);
    }

    @Override
    public String getCategory() {
        return "Others";
    }
}
