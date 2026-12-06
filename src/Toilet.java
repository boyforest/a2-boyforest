/** A toilet supports inspections but is not an attraction. */
public final class Toilet implements Inspectable {
    private final String id;
    private final String name;
    private Staff inspector;
    private String lastInspectionResult = "Not inspected yet";

    /** Creates a toilet with a numeric ID and a nonempty name. */
    public Toilet(String id, String name) {
        if (id == null || !id.matches("[0-9]+")) {
            throw new IllegalArgumentException("Toilet ID must contain digits only.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Toilet name must not be empty.");
        }
        this.id = id;
        this.name = name.trim();
    }

    /** Closes the toilet until the inspection is completed. */
    @Override
    public void startInspection(Staff staff) {
        if (staff == null) {
            System.out.println(name + ": inspection refused; staff is missing.");
            return;
        }
        if (!isOpen()) {
            System.out.println(name + ": inspection refused; already being inspected.");
            return;
        }
        inspector = staff;
        System.out.println(name + ": inspection started by " + staff.getName() + "; CLOSED.");
    }

    /** Saves a nonempty result from the assigned inspector and reopens the toilet. */
    @Override
    public void finishInspection(Staff staff, String result) {
        if (inspector == null) {
            System.out.println(name + ": cannot finish; no inspection is in progress.");
            return;
        }
        if (staff == null || !inspector.getId().equals(staff.getId())) {
            System.out.println(name + ": cannot finish; staff is not the assigned inspector.");
            return;
        }
        if (result == null || result.trim().isEmpty()) {
            System.out.println(name + ": cannot finish; inspection result is empty.");
            return;
        }
        lastInspectionResult = result.trim();
        inspector = null;
        System.out.println(name + ": inspection finished by " + staff.getName()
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

    /** Allows a visitor to use the toilet only while it is open. */
    public void use(Visitor visitor) {
        if (visitor == null) {
            System.out.println(name + ": cannot use; visitor is missing.");
            return;
        }
        if (!isOpen()) {
            System.out.println(name + ": cannot use; CLOSED for inspection.");
            return;
        }
        System.out.println(name + ": used by " + visitor.getName() + ".");
    }

    /** Prints the toilet details and its inspection state. */
    @Override
    public String toString() {
        return "Toilet{id='" + id + "', name='" + name + "', open=" + isOpen()
                + ", lastInspection='" + lastInspectionResult + "'}";
    }
}
