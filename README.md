# A2-boyforest

A Java console application for managing a theme park. `AssignmentTwo.main()` demonstrates all eight assignment parts, separated by comments and console headings. The project uses the Java standard library and requires Java 8 or later.

## Compile and run

Run these commands from the project root:

```bash
mkdir -p out
javac -Xlint:all -d out src/*.java
java -cp out AssignmentTwo
```

No external libraries or build tools are required. Generated class files are stored in `out/`, and running Part 7 creates backup examples in `data/`. Both directories are excluded from Git.

## Part 1: Staff and visitors

- `Staff` and `Visitor` store a digits-only ID, name, age, and role or ticket type.
- Private, final fields and constructor validation prevent invalid objects.
- `toString()` displays all staff and visitor details.
- Visitor identity is based on ID through `equals()` and `hashCode()`.
- `Visitor implements Comparable<Visitor>` provides ascending age ordering.
- The demonstration creates and prints objects, compares two visitor objects with the same ID, sorts visitors by age, and reports an invalid ID.

## Part 2: Attractions and inspections

- The abstract `Attraction` class stores the common details of rides and shows and cannot be instantiated directly.
- `Ride` and `Show` extend `Attraction`. `Toilet` is a separate class.
- `Ride` and `Toilet` implement `Inspectable`; `Show` does not support inspections.
- Operators can be assigned and removed, with messages explaining failed operations.
- Starting an inspection closes the facility. The assigned inspector records a result to complete the inspection and reopen it.
- The demonstration attempts to use facilities during inspection and again after they reopen.

## Part 3: Visitor queues

- Each attraction has its own `Queue<Visitor>`, implemented using `LinkedList` without a preset capacity limit.
- `addToQueue()` adds a visitor at the back; `removeNextVisitor()` removes and returns the visitor at the front.
- `displayQueue()` prints visitors in FIFO order without changing the queue.
- Alex, Bella, and Chen join in that order. Removing Alex leaves Bella followed by Chen.
- The demonstration also shows independent attraction queues, an empty-queue removal, and a rejected null visitor.

## Part 4: Service history and sorting

- `addToHistory()` retains every service record, including repeated visits by the same person.
- `hasVisited()` searches by visitor ID, and `getHistoryCount()` counts records, including repeats.
- `displayHistory()` prints records in their original order and identifies an empty history.
- `displayHistoryByAge()` uses the visitor's natural age ordering.
- `displayHistoryByNameAndTicketType()` uses a separate `Comparator` to sort alphabetically by name, then by ticket type.
- Two visitors named Alex have different ticket types to demonstrate the second sorting field.
- Both sorting methods operate on copies, preserving the original history and duplicates. The example contains five records, including two for visitor ID `2001`.

## Part 5: Attraction cycles

- `Ride` and `Show` implement their own `runCycle()` rules and share the service logic in `Attraction`.
- A cycle removes visitors in FIFO order, serves up to the attraction's capacity, adds service records, and increments the completed cycle count.
- The ride has capacity two. With Bella, Chen, and Alex waiting, its first cycle serves Bella and Chen, and its second cycle serves Alex.
- A ride refuses to run without an operator, with an empty queue, or while closed for inspection. Refused attempts leave the queue, history, and cycle count unchanged.
- A show requires an operator but completes a performance with an empty queue. That performance increments its cycle count without adding service records.
- The demonstration displays queues, histories, and cycle counts before and after operation, along with failure reasons.

## Part 6: Whole-park management

- `ThemePark` uses a `LinkedHashMap` to store different attraction types and look them up directly by unique ID. Duplicate IDs are rejected.
- Each attraction's service count is its history size. A `HashSet<Visitor>` counts distinct visitor IDs across the park.
- At the end of this demonstration, the ride has eight services and the show has one: nine services in total, involving four distinct visitors.

## Part 7: File backup and recovery

A single UTF-8 text file, `data/park-backup.txt`, stores the park. Keeping related records in one file makes it easy to inspect and preserves their order.

The first line is `PARK|1`. Each remaining line contains one record separated by `|`. An attraction record must appear before records that reference it.

```text
ATTRACTION|type|attractionId|name|capacity|cycleCount
OPERATOR|attractionId|staffId|name|age|role
QUEUE|attractionId|visitorId|name|age|ticketType
HISTORY|attractionId|visitorId|name|age|ticketType
INSPECTION|attractionId|lastResult
```

- Attraction types are `RIDE` and `SHOW`.
- Queue records preserve waiting order. History records preserve all visits, including duplicates and visitor details.
- An inspection record may append `|staffId|name|age|role` to restore an inspection in progress and keep the ride closed.
- Text fields cannot contain `|` or line breaks. Saving reports an error if such a field is found. Backups should be made after running tasks finish.
- `try-with-resources` closes files automatically. Missing or unreadable files produce clear error messages. Malformed records are reported with line numbers and skipped so other valid data can be recovered.
- Loading creates a new park. The demonstration verifies attraction details, operators, cycle counts, queue order, and repeated history records, then runs a recovered ride to confirm it can continue operating.
- The demonstration also tests a missing file and creates `data/park-damaged.txt` with two invalid records followed by a valid record, confirming that recovery continues after errors.
- Toilet data is not included because toilets are not attractions managed by `ThemePark`.

## Part 8: Concurrent attraction cycles

- `AttractionTask implements Runnable`. Two `Thread` objects run a ride and a show, each for two cycles.
- Each attraction has capacity two and four waiting visitors. Both workers are started before the main thread calls `join()` on each.
- `ThemePark` stores a shared `long` service counter. Its `synchronized recordServices()` method prevents concurrent updates from overwriting each other.
- Registration counts an attraction's existing history. Every later history record updates the same counter, whether added manually, through a cycle, or during file recovery.
- Registration, operator assignment, and queue preparation happen before workers start. Each attraction is handled by one worker. Statistics and backups are accessed after workers finish.
- The final result is eight services and four distinct visitors. The demonstration checks the service total and verifies that both attractions completed two cycles.
- Basic threads are sufficient for these two fixed tasks. For a larger number of attractions, a fixed-size thread pool could reuse threads and limit concurrent work; a thread pool is not implemented here.

`canUse()` only checks whether an attraction is open and has an operator. Calling `removeNextVisitor()` alone does not record a service; `runCycle()` removes visitors and records their services.
