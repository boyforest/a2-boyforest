/** A shared inspection contract for rides and toilets. */
public interface Inspectable {
    /** Starts an employee's inspection and closes the facility. */
    void startInspection(Staff staff);

    /** Records the inspector's result and reopens the facility. */
    void finishInspection(Staff staff, String result);

    /** Returns whether the facility is open. */
    boolean isOpen();
}
