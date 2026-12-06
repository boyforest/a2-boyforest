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
    // LinkedList provides a FIFO queue without a fixed capacity.
    private final Queue<Visitor> queue = new LinkedList<Visitor>();
    // History operations will be added in Part 4.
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

    /** Adds a visitor to the back of this attraction's waiting queue. */
    public void addToQueue(Visitor visitor) {
        if (visitor == null) {
            System.out.println(name + ": cannot join queue; visitor is missing.");
            return;
        }
        queue.offer(visitor);
        System.out.println(name + ": joined queue: " + visitor);
    }

    /** Removes the queue head, or returns null if empty; no service is recorded. */
    public Visitor removeNextVisitor() {
        Visitor visitor = queue.poll();
        if (visitor == null) {
            System.out.println(name + ": cannot remove visitor; queue is empty.");
        } else {
            System.out.println(name + ": removed queue head: " + visitor);
        }
        return visitor;
    }

    /** Prints visitors from the queue head to its tail without changing the queue. */
    public void displayQueue() {
        System.out.println(name + ": waiting queue, front to back (" + queue.size() + "):");
        if (queue.isEmpty()) {
            System.out.println("  (empty)");
        }
        for (Visitor visitor : queue) {
            System.out.println("  " + visitor);
        }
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
