import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/** Stores the information shared by rides and shows. */
public abstract class Attraction {
    private final String id;
    private final String name;
    private final int capacity;
    private Staff operator;
    private int cycleCount;
    private ThemePark park;
    // LinkedList provides a FIFO queue without a fixed capacity.
    private final Queue<Visitor> queue = new LinkedList<Visitor>();
    // A list retains every service record, including repeated visits.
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

    /** Returns a copy of the waiting queue in FIFO order. */
    public List<Visitor> getQueue() {
        return new ArrayList<Visitor>(queue);
    }

    /** Adds one service record, including when the visitor has visited before. */
    public void addToHistory(Visitor visitor) {
        if (visitor == null) {
            System.out.println(name + ": cannot record service; visitor is missing.");
            return;
        }
        history.add(visitor);
        if (park != null) {
            park.recordServices(1);
        }
        System.out.println(name + ": service recorded: " + visitor);
    }

    /** Connects this attraction to one park so new services update its shared total. */
    boolean attachToPark(ThemePark owner) {
        if (park != null) {
            System.out.println(name + ": cannot register; already belongs to a park.");
            return false;
        }
        park = owner;
        System.out.println(name + ": attached to park.");
        return true;
    }

    /** Checks whether a visitor ID appears in this attraction's history. */
    public boolean hasVisited(Visitor visitor) {
        return history.contains(visitor);
    }

    /** Returns the number of service records, including repeated visits. */
    public int getHistoryCount() {
        return history.size();
    }

    /** Returns a copy of the history, preserving order and repeated records. */
    public List<Visitor> getHistory() {
        return new ArrayList<Visitor>(history);
    }

    /** Prints the service history in its original recorded order. */
    public void displayHistory() {
        System.out.println(name + ": service history (" + history.size() + "):");
        printHistory(history);
    }

    /** Sorts a copy by visitor age without changing the recorded order. */
    public void displayHistoryByAge() {
        List<Visitor> sorted = new ArrayList<Visitor>(history);
        Collections.sort(sorted);
        System.out.println(name + ": history sorted by age:");
        printHistory(sorted);
    }

    /** Sorts a copy by name, then ticket type, independently of age. */
    public void displayHistoryByNameAndTicketType() {
        List<Visitor> sorted = new ArrayList<Visitor>(history);
        Collections.sort(sorted, new VisitorNameTicketComparator());
        System.out.println(name + ": history sorted by name, then ticket type:");
        printHistory(sorted);
    }

    private void printHistory(List<Visitor> records) {
        if (records.isEmpty()) {
            System.out.println("  (empty)");
        }
        for (Visitor visitor : records) {
            System.out.println("  " + visitor);
        }
    }

    /** Returns the number of successfully completed cycles. */
    public int getCycleCount() {
        return cycleCount;
    }

    /** Restores a validated cycle count when loading a backup. */
    void restoreCycleCount(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Cycle count must not be negative.");
        }
        cycleCount = count;
        System.out.println(name + ": cycle count restored: " + count);
    }

    /** Runs one cycle using the rules of the concrete attraction. */
    public abstract boolean runCycle();

    /** Lets subclasses check whether anyone is waiting without exposing the queue. */
    protected boolean isQueueEmpty() {
        return queue.isEmpty();
    }

    /** Serves one FIFO group and counts the cycle after its conditions are checked. */
    protected void completeCycle() {
        int served = 0;
        while (served < capacity && !queue.isEmpty()) {
            Visitor visitor = removeNextVisitor();
            addToHistory(visitor);
            served++;
        }
        cycleCount++;
        System.out.println(name + ": cycle " + cycleCount + " completed; served "
                + served + " visitor(s); still waiting=" + queue.size() + ".");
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
                + ", historySize=" + history.size() + ", cycles=" + cycleCount
                + ", open=" + isOpen() + "}";
    }
}
