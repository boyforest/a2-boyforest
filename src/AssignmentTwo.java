import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Entry point for the A2-boyforest project. */
public final class AssignmentTwo {
    private AssignmentTwo() {
    }

    /** Runs the first part of the assignment for acceptance. */
    public static void main(String[] args) {
        // Part 1: Create staff and visitors, print details, compare identity and sort age.
        System.out.println("========== Part 1: Staff and Visitors ==========");

        Staff staff = new Staff("1001", "Morgan", 31, "Ride Operator");
        Visitor visitor1 = new Visitor("2001", "Alex", 24, "Day Ticket");
        Visitor visitor2 = new Visitor("2002", "Bella", 12, "Child Ticket");
        Visitor visitor3 = new Visitor("2003", "Chen", 35, "Annual Ticket");
        Visitor samePerson = new Visitor("2001", "Alex", 24, "Day Ticket");

        System.out.println("Staff: " + staff);
        System.out.println("Visitors:");
        List<Visitor> visitors = new ArrayList<Visitor>();
        visitors.add(visitor1);
        visitors.add(visitor2);
        visitors.add(visitor3);
        for (Visitor visitor : visitors) {
            System.out.println("  " + visitor);
        }

        System.out.println("Same visitor ID 2001: " + visitor1.equals(samePerson));
        Collections.sort(visitors);
        System.out.println("Visitors sorted by age:");
        for (Visitor visitor : visitors) {
            System.out.println("  " + visitor);
        }

        try {
            new Visitor("A-01", "Invalid", 20, "Day Ticket");
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid visitor rejected: " + exception.getMessage());
        }

        // Part 2: Will be added after Part 1 acceptance.
        // Part 3: Will be added after Part 2 acceptance.
        // Part 4: Will be added after Part 3 acceptance.
        // Part 5: Will be added after Part 4 acceptance.
        // Part 6: Will be added after Part 5 acceptance.
        // Part 7: Will be added after Part 6 acceptance.
        // Part 8: Will be added after Part 7 acceptance.
    }
}
