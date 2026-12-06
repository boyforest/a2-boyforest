import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Entry point for the A2-boyforest project. */
public final class AssignmentTwo {
    private AssignmentTwo() {
    }

    /** Runs Parts 1 to 4 of the assignment for acceptance. */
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

        // Part 2: Model rides, shows and toilets, assign staff and perform inspections.
        System.out.println("\n========== Part 2: Attractions and Inspections ==========");
        Ride ride = new Ride("3001", "Sky Coaster", 2);
        Show show = new Show("3002", "Magic Show", 10);
        Toilet toilet = new Toilet("4001", "Central Toilet");
        Staff inspector = new Staff("1002", "Taylor", 42, "Inspector");

        // Ride and Show are accessed through their shared parent type.
        Attraction[] attractions = {ride, show};
        for (Attraction attraction : attractions) {
            System.out.println(attraction);
            attraction.assignOperator(staff);
            attraction.removeOperator();
            attraction.canUse();
            attraction.assignOperator(staff);
        }
        System.out.println(toilet);
        System.out.println("Inspector: " + inspector);

        inspector.startInspection(ride);
        System.out.println("Ride open during inspection: " + ride.isOpen());
        ride.canUse();
        inspector.finishInspection(ride, "PASS - safety checks completed");
        ride.canUse();
        System.out.println("Ride inspection result: " + ride.getLastInspectionResult());

        inspector.startInspection(toilet);
        System.out.println("Toilet open during inspection: " + toilet.isOpen());
        toilet.use(visitor1);
        inspector.finishInspection(toilet, "PASS - cleaning checks completed");
        toilet.use(visitor1);
        System.out.println("Toilet inspection result: " + toilet.getLastInspectionResult());
        System.out.println("Show open: " + show.isOpen());

        // Part 3: Add visitors, display FIFO queues and remove the next visitor.
        System.out.println("\n========== Part 3: Visitor Queues ==========");
        ride.addToQueue(visitor1);
        ride.addToQueue(visitor2);
        ride.addToQueue(visitor3);
        ride.displayQueue();
        ride.removeNextVisitor(); // Alex arrived first, so Alex is removed first.
        ride.displayQueue();

        // Each attraction has its own queue; the show's queue is initially empty.
        show.displayQueue();
        show.removeNextVisitor();
        show.addToQueue(visitor1);
        show.displayQueue();
        ride.displayQueue(); // Still contains Bella and Chen, in that order.
        ride.addToQueue(null); // Invalid input is rejected with a clear message.

        // Part 4: Record repeat visits, search history and display two sort orders.
        System.out.println("\n========== Part 4: Service History ==========");
        Visitor visitor4 = new Visitor("2004", "Alex", 18, "Annual Ticket");
        ride.addToHistory(visitor1);
        ride.addToHistory(visitor3);
        ride.addToHistory(visitor4);
        ride.addToHistory(visitor2);
        ride.addToHistory(samePerson); // ID 2001 appears twice; both records are kept.

        System.out.println("Alex (ID 2001) has visited: " + ride.hasVisited(samePerson));
        Visitor newVisitor = new Visitor("2005", "Dana", 28, "Day Ticket");
        System.out.println("Dana (ID 2005) has visited: " + ride.hasVisited(newVisitor));
        System.out.println("Service record count, including repeats: " + ride.getHistoryCount());
        ride.displayHistory();
        ride.displayHistoryByAge();
        ride.displayHistoryByNameAndTicketType();
        ride.displayHistory(); // Sorting the copies leaves this order unchanged.
        show.displayHistory(); // The show's history is independent and still empty.
        ride.addToHistory(null);

        // Part 5: Will be added after Part 4 acceptance.
        // Part 6: Will be added after Part 5 acceptance.
        // Part 7: Will be added after Part 6 acceptance.
        // Part 8: Will be added after Part 7 acceptance.
    }
}
