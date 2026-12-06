/** Stores the basic information for one visitor. */
public final class Visitor implements Comparable<Visitor> {
    private final String id;
    private final String name;
    private final int age;
    private final String ticketType;

    /** Creates a visitor with a numeric ID, valid age and ticket type. */
    public Visitor(String id, String name, int age, String ticketType) {
        if (id == null || !id.matches("[0-9]+")) {
            throw new IllegalArgumentException("Visitor ID must contain digits only.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Visitor name must not be empty.");
        }
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Visitor age must be between 0 and 120.");
        }
        if (ticketType == null || ticketType.trim().isEmpty()) {
            throw new IllegalArgumentException("Ticket type must not be empty.");
        }
        this.id = id;
        this.name = name.trim();
        this.age = age;
        this.ticketType = ticketType.trim();
    }

    /** Returns the visitor ID. */
    public String getId() {
        return id;
    }

    /** Returns the visitor name. */
    public String getName() {
        return name;
    }

    /** Returns the visitor age. */
    public int getAge() {
        return age;
    }

    /** Returns the ticket type. */
    public String getTicketType() {
        return ticketType;
    }

    /** Sorts visitors by age. */
    @Override
    public int compareTo(Visitor other) {
        return Integer.compare(age, other.age);
    }

    /** Two visitor objects describe the same person when their IDs match. */
    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Visitor)) {
            return false;
        }
        Visitor other = (Visitor) object;
        return id.equals(other.id);
    }

    /** Keeps hash-based collections consistent with equals. */
    @Override
    public int hashCode() {
        return id.hashCode();
    }

    /** Prints all visitor fields in a readable format. */
    @Override
    public String toString() {
        return "Visitor{id='" + id + "', name='" + name + "', age=" + age
                + ", ticketType='" + ticketType + "'}";
    }
}
