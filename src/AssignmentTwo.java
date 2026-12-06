import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Entry point for the A2-boyforest project. */
public final class AssignmentTwo {
    private AssignmentTwo() {
    }

    /**
     * Runs all eight parts of the assignment.
     *
     * @throws IOException if the demonstration data directory or damaged file cannot be created
     * @throws InterruptedException if the main thread is interrupted while waiting for workers
     */
    public static void main(String[] args) throws IOException, InterruptedException {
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

        // Part 5: Run capacity-limited cycles and demonstrate ride/show conditions.
        System.out.println("\n========== Part 5: Attraction Cycles ==========");
        ride.addToQueue(visitor1); // Bella, Chen, Alex are waiting; capacity is 2.
        System.out.println("Before ride cycle: " + ride);
        ride.displayQueue();
        ride.displayHistory();
        ride.runCycle();
        System.out.println("After ride cycle: " + ride);
        ride.displayQueue(); // Alex remains after Bella and Chen are served.
        ride.displayHistory();

        inspector.startInspection(ride);
        System.out.println("Ride cycle while closed: " + ride.runCycle());
        inspector.finishInspection(ride, "PASS - ride ready to operate");
        ride.removeOperator();
        System.out.println("Ride cycle without operator: " + ride.runCycle());
        System.out.println("Ride cycles after refused attempts: " + ride.getCycleCount());
        ride.displayQueue(); // Refused attempts must leave Alex waiting.
        ride.assignOperator(staff);
        ride.runCycle(); // Only Alex is waiting, so this cycle serves just one visitor.
        System.out.println("Ride cycle with empty queue: " + ride.runCycle());
        System.out.println("Final ride cycles: " + ride.getCycleCount());

        show.removeOperator();
        System.out.println("Show cycle without operator: " + show.runCycle());
        System.out.println("Show cycles after refused attempt: " + show.getCycleCount());
        show.assignOperator(staff);
        System.out.println("Before show cycle: " + show);
        show.displayQueue();
        show.displayHistory();
        show.runCycle(); // Alex has been waiting since Part 3.
        System.out.println("After show cycle: " + show);
        show.displayQueue();
        show.displayHistory();
        System.out.println("Show cycle with empty queue: " + show.runCycle());
        System.out.println("Final show cycles: " + show.getCycleCount());
        System.out.println("Show service records after empty performance: " + show.getHistoryCount());

        // Part 6: Register attractions, look up IDs and calculate park statistics.
        System.out.println("\n========== Part 6: Theme Park Management ==========");
        ThemePark park = new ThemePark();
        park.registerAttraction(ride);
        park.registerAttraction(show);
        park.registerAttraction(new Ride("3001", "Duplicate Coaster", 2));
        System.out.println("Lookup 3001: " + park.findAttraction("3001"));
        park.findAttraction("9999");
        park.displayStatistics(); // Ride: 8 services; show: 1; distinct visitors: 4.

        // Part 7: Save, restore, verify and continue working; test damaged/missing files.
        System.out.println("\n========== Part 7: File Backup and Recovery ==========");
        ride.addToQueue(visitor1);
        ride.addToQueue(visitor2);
        ride.addToQueue(visitor3);
        show.addToQueue(visitor4);
        show.addToQueue(visitor1);
        File dataDirectory = new File("data");
        if (!dataDirectory.isDirectory() && !dataDirectory.mkdirs()) {
            throw new IOException("Cannot create the data directory.");
        }
        String backup = new File(dataDirectory, "park-backup.txt").getPath();
        check(ParkFileManager.save(park, backup), "Park backup saved");
        ThemePark restored = ParkFileManager.load(backup);
        verifyRecovery(park, restored);
        for (Attraction attraction : restored.getAttractions()) {
            System.out.println(attraction);
            attraction.displayQueue();
            attraction.displayHistory();
        }
        restored.displayStatistics();
        check(restored.findAttraction("3001").runCycle(), "Recovered ride continues operating");

        File missing = new File(dataDirectory, "missing-example.txt");
        while (missing.exists()) {
            missing = new File(missing.getPath() + ".missing");
        }
        check(ParkFileManager.load(missing.getPath()).getAttractions().isEmpty(),
                "Missing file handled without crashing");
        String damaged = new File(dataDirectory, "park-damaged.txt").getPath();
        check(ParkFileManager.save(park, damaged), "Damaged-file base saved");
        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(damaged, true), StandardCharsets.UTF_8))) {
            writer.write("QUEUE|3001|9001|Broken Visitor|not-a-number|Day Ticket");
            writer.newLine();
            writer.write("UNKNOWN|invalid record");
            writer.newLine();
            writer.write("HISTORY|3001|9002|Recovered Visitor|22|Day Ticket");
            writer.newLine();
        }
        System.out.println("File: appended two bad records followed by one valid history record.");
        ThemePark salvaged = ParkFileManager.load(damaged);
        check(salvaged.getAttractions().size() == 2, "Valid attractions survive bad records");
        check(salvaged.getTotalServiceCount() == park.getTotalServiceCount() + 1,
                "Valid record after bad records is also recovered");

        // Part 8: Run attractions concurrently and wait before checking the shared total.
        System.out.println("\n========== Part 8: Concurrent Attraction Cycles ==========");
        ThemePark concurrentPark = new ThemePark();
        Attraction concurrentRide = new Ride("5001", "Parallel Coaster", 2);
        Attraction concurrentShow = new Show("5002", "Parallel Show", 2);
        concurrentPark.registerAttraction(concurrentRide);
        concurrentPark.registerAttraction(concurrentShow);
        concurrentRide.assignOperator(staff);
        concurrentShow.assignOperator(inspector);
        Visitor[] concurrentVisitors = {visitor1, visitor2, visitor3, visitor4};
        for (Visitor visitor : concurrentVisitors) {
            concurrentRide.addToQueue(visitor);
            concurrentShow.addToQueue(visitor);
        }
        long expected = concurrentPark.getTotalServiceCount()
                + concurrentRide.getQueue().size() + concurrentShow.getQueue().size();
        Thread rideThread = new Thread(new AttractionTask(concurrentRide, 2), "Ride-worker");
        Thread showThread = new Thread(new AttractionTask(concurrentShow, 2), "Show-worker");
        rideThread.start();
        showThread.start();
        // Start both workers before waiting, so they can run concurrently.
        rideThread.join();
        showThread.join();
        System.out.println("All workers finished. Expected services=" + expected
                + "; actual services=" + concurrentPark.getTotalServiceCount());
        check(concurrentPark.getTotalServiceCount() == expected, "Shared service total is correct");
        check(concurrentRide.getCycleCount() == 2 && concurrentShow.getCycleCount() == 2,
                "Both attractions completed two cycles");
        concurrentPark.displayStatistics();
        System.out.println("\nAll eight parts completed successfully.");
    }

    private static void verifyRecovery(ThemePark original, ThemePark restored) {
        check(original.getAttractions().size() == restored.getAttractions().size(),
                "Attraction count restored");
        for (Attraction before : original.getAttractions()) {
            Attraction after = restored.findAttraction(before.getId());
            check(after != null, "Attraction ID restored: " + before.getId());
            check(before.toString().equals(after.toString()),
                    "Type, details, operator, cycles and inspection restored: " + before.getId());
            // Visitor.equals checks ID only; compare all displayed fields here as well.
            check(before.getQueue().toString().equals(after.getQueue().toString()),
                    "Queue details and order restored: " + before.getId());
            check(before.getHistory().toString().equals(after.getHistory().toString()),
                    "History details and repeat records restored: " + before.getId());
        }
        check(original.getTotalServiceCount() == restored.getTotalServiceCount(),
                "Total service count restored");
        check(original.getUniqueVisitorCount() == restored.getUniqueVisitorCount(),
                "Distinct visitor count restored");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new IllegalStateException("Verification failed: " + message);
        }
        System.out.println("[CHECK PASS] " + message);
    }
}
