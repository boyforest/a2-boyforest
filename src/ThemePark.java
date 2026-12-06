import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Manages attractions by ID and calculates whole-park service statistics. */
public final class ThemePark {
    private final Map<String, Attraction> attractions = new LinkedHashMap<String, Attraction>();

    /** Registers an attraction unless its ID is already used in this park. */
    public boolean registerAttraction(Attraction attraction) {
        if (attraction == null) {
            System.out.println("Park: cannot register; attraction is missing.");
            return false;
        }
        if (attractions.containsKey(attraction.getId())) {
            System.out.println("Park: cannot register; duplicate ID " + attraction.getId() + ".");
            return false;
        }
        attractions.put(attraction.getId(), attraction);
        System.out.println("Park: registered " + attraction.getId() + " - " + attraction.getName());
        return true;
    }

    /** Looks up an attraction directly by ID, returning null when it is missing. */
    public Attraction findAttraction(String id) {
        Attraction attraction = attractions.get(id);
        if (attraction == null) {
            System.out.println("Park: attraction ID " + id + " was not found.");
        }
        return attraction;
    }

    /** Returns a copy of the registry in registration order. */
    public List<Attraction> getAttractions() {
        return new ArrayList<Attraction>(attractions.values());
    }

    /** Counts all services, including repeated visits by the same person. */
    public long getTotalServiceCount() {
        long total = 0;
        for (Attraction attraction : attractions.values()) {
            total += attraction.getHistoryCount();
        }
        return total;
    }

    /** Counts different visitor IDs across all attraction histories. */
    public int getUniqueVisitorCount() {
        Set<Visitor> visitors = new HashSet<Visitor>();
        for (Attraction attraction : attractions.values()) {
            visitors.addAll(attraction.getHistory());
        }
        return visitors.size();
    }

    /** Prints each attraction's service count and the whole-park statistics. */
    public void displayStatistics() {
        for (Attraction attraction : attractions.values()) {
            System.out.println(attraction.getName() + ": " + attraction.getHistoryCount()
                    + " service(s).");
        }
        System.out.println("Park total services: " + getTotalServiceCount());
        System.out.println("Park distinct visitors: " + getUniqueVisitorCount());
    }
}
