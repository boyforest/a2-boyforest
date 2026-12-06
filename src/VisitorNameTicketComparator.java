import java.util.Comparator;

/** Provides a name-and-ticket ordering separate from Visitor's age ordering. */
public final class VisitorNameTicketComparator implements Comparator<Visitor> {
    /** Compares names alphabetically, then ticket types for matching names. */
    @Override
    public int compare(Visitor first, Visitor second) {
        int nameResult = first.getName().compareTo(second.getName());
        if (nameResult != 0) {
            return nameResult;
        }
        return first.getTicketType().compareTo(second.getTicketType());
    }
}
