// ===== MEMBER 2 | 06 Inheritance (extends, super), 09 Polymorphism (@Override) =====

// C4 M2
public class Clothes extends Item { // CHANGED: added public

    public Clothes(String name, String location, String details) {
        super(name, location, details);
    }

    @Override
    public String getCategory() {
        return "Clothes";
    }
}

