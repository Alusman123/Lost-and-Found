// C5 M2
public class SchoolSupply extends Item { // CHANGED: added public

    public SchoolSupply(String name, String location, String details) {
        super(name, location, details);
    }

    @Override
    public String getCategory() {
        return "School Supplies";
    }
}

