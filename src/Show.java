/** A show is an attraction and does not support staff inspections. */
public final class Show extends Attraction {
    /** Creates a show with the specified audience capacity per cycle. */
    public Show(String id, String name, int capacity) {
        super(id, name, capacity);
    }

    /** Performs with an operator, even when nobody is waiting. */
    @Override
    public boolean runCycle() {
        if (!canUse()) {
            return false;
        }
        completeCycle();
        return true;
    }

    /** Shows do not close for inspection; using one still requires an operator. */
    @Override
    public boolean isOpen() {
        return true;
    }

    /** Prints the show details. */
    @Override
    public String toString() {
        return "Show: " + super.toString();
    }
}
