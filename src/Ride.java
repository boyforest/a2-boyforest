/** A ride is an attraction that closes while an employee inspects it. */
public final class Ride extends Attraction implements Inspectable {
    private Staff inspector;
    private String lastInspectionResult = "Not inspected yet";

    /** Creates an initially open ride. */
    public Ride(String id, String name, int capacity) {
        super(id, name, capacity);
    }

    /** Runs only when open, with an operator and at least one waiting visitor. */
    @Override
    public boolean runCycle() {
        if (!canUse()) {
            return false;
        }
        if (isQueueEmpty()) {
            System.out.println(getName() + ": cycle refused; queue is empty.");
            return false;
        }
        completeCycle();
        return true;
    }

    /** Closes the ride until the inspection is completed. */
    @Override
    public void startInspection(Staff staff) {
        if (staff == null) {
            System.out.println(getName() + ": inspection refused; staff is missing.");
            return;
        }
        if (!isOpen()) {
            System.out.println(getName() + ": inspection refused; already being inspected.");
            return;
        }
        inspector = staff;
        System.out.println(getName() + ": inspection started by " + staff.getName() + "; CLOSED.");
    }

    /** Saves a nonempty result from the assigned inspector and reopens the ride. */
    @Override
    public void finishInspection(Staff staff, String result) {
        if (inspector == null) {
            System.out.println(getName() + ": cannot finish; no inspection is in progress.");
            return;
        }
        if (staff == null || !inspector.getId().equals(staff.getId())) {
            System.out.println(getName() + ": cannot finish; staff is not the assigned inspector.");
            return;
        }
        if (result == null || result.trim().isEmpty()) {
            System.out.println(getName() + ": cannot finish; inspection result is empty.");
            return;
        }
        lastInspectionResult = result.trim();
        inspector = null;
        System.out.println(getName() + ": inspection finished by " + staff.getName()
                + "; result=" + lastInspectionResult + "; OPEN.");
    }

    /** Returns false during an inspection. */
    @Override
    public boolean isOpen() {
        return inspector == null;
    }

    /** Returns the last completed inspection result. */
    public String getLastInspectionResult() {
        return lastInspectionResult;
    }

    /** Returns the active inspector, or null while the ride is open. */
    public Staff getInspector() {
        return inspector;
    }

    /** Restores the last inspection result and any inspection still in progress. */
    void restoreInspection(String result, Staff activeInspector) {
        if (result == null || result.trim().isEmpty()) {
            throw new IllegalArgumentException("Inspection result must not be empty.");
        }
        lastInspectionResult = result.trim();
        inspector = activeInspector;
        System.out.println(getName() + ": inspection restored; open=" + isOpen()
                + "; result=" + lastInspectionResult);
    }

    /** Prints the ride details and its last inspection result. */
    @Override
    public String toString() {
        return "Ride: " + super.toString() + ", lastInspection='" + lastInspectionResult + "'";
    }
}
