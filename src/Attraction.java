import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/** Stores the information shared by rides and shows. */
public abstract class Attraction {
    private final String id;
    private final String name;
    private final int capacity;
    private Staff operator;
    // Queue and history operations will be added in Parts 3 and 4.
    private final Queue<Visitor> queue = new LinkedList<Visitor>();
    private final List<Visitor> history = new ArrayList<Visitor>();

    /** Creates an attraction with a numeric ID and a positive cycle capacity. */
    protected Attraction(String id, String name, int capacity) {
        if (id == null || !id.matches("[0-9]+")) {
            throw new IllegalArgumentException("Attraction ID must contain digits only.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Attraction name must not be empty.");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Attraction capacity must be positive.");
        }
        this.id = id;
        this.name = name.trim();
        this.capacity = capacity;
    }

    /** Returns the attraction ID. */
    public String getId() {
        return id;
    }

    /** Returns the attraction name. */
    public String getName() {
        return name;
    }

    /** Returns the maximum number of visitors per cycle. */
    public int getCapacity() {
        return capacity;
    }

    /** Returns the assigned employee, or null if no employee is assigned. */
    public Staff getOperator() {
        return operator;
    }

    /** Assigns an employee to operate this attraction. */
    public void assignOperator(Staff staff) {
        if (staff == null) {
            System.out.println(name + ": cannot assign operator; staff is missing.");
            return;
        }
        operator = staff;
        System.out.println(name + ": operator assigned: " + staff.getName());
    }

    /** Removes the currently assigned employee. */
    public void removeOperator() {
        if (operator == null) {
            System.out.println(name + ": cannot remove operator; none is assigned.");
            return;
        }
        System.out.println(name + ": operator removed: " + operator.getName());
        operator = null;
    }

    /** Returns the open state defined by the concrete attraction. */
    public abstract boolean isOpen();

    /** Checks availability without running a cycle or serving visitors. */
    public boolean canUse() {
        if (!isOpen()) {
            System.out.println(name + ": cannot use; CLOSED for inspection.");
            return false;
        }
        if (operator == null) {
            System.out.println(name + ": cannot use; no operator is assigned.");
            return false;
        }
        System.out.println(name + ": OPEN and available for use.");
        return true;
    }

    /** Prints the common fields and the concrete attraction's open state. */
    @Override
    public String toString() {
        return "Attraction{id='" + id + "', name='" + name + "', capacity=" + capacity
                + ", operator=" + operator + ", queueSize=" + queue.size()
                + ", historySize=" + history.size() + ", open=" + isOpen() + "}";
    }
}
