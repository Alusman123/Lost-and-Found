// ===== MEMBER 1 =====

// C1 M1 | Handout 08 Interfaces
public interface Claimable { // CHANGED: added public

    int MAX_ITEMS = 50;

    boolean isClaimed();

    void setClaimed(boolean claimed);
}
