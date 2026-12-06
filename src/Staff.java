/** Stores the basic information for one park employee. */
public final class Staff {
    private final String id;
    private final String name;
    private final int age;
    private final String role;

    /** Creates a staff member with a numeric ID and a valid age. */
    public Staff(String id, String name, int age, String role) {
        if (id == null || !id.matches("[0-9]+")) {
            throw new IllegalArgumentException("Staff ID must contain digits only.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Staff name must not be empty.");
        }
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Staff age must be between 0 and 120.");
        }
        if (role == null || role.trim().isEmpty()) {
            throw new IllegalArgumentException("Staff role must not be empty.");
        }
        this.id = id;
        this.name = name.trim();
        this.age = age;
        this.role = role.trim();
    }

    /** Returns the employee ID. */
    public String getId() {
        return id;
    }

    /** Returns the employee name. */
    public String getName() {
        return name;
    }

    /** Returns the employee age. */
    public int getAge() {
        return age;
    }

    /** Returns the employee role. */
    public String getRole() {
        return role;
    }

    /** Starts an inspection through the shared Inspectable interface. */
    public void startInspection(Inspectable facility) {
        if (facility == null) {
            System.out.println(name + ": cannot inspect; facility is missing.");
            return;
        }
        facility.startInspection(this);
    }

    /** Completes an inspection through the same interface. */
    public void finishInspection(Inspectable facility, String result) {
        if (facility == null) {
            System.out.println(name + ": cannot finish inspection; facility is missing.");
            return;
        }
        facility.finishInspection(this, result);
    }

    /** Prints all employee fields in a readable format. */
    @Override
    public String toString() {
        return "Staff{id='" + id + "', name='" + name + "', age=" + age
                + ", role='" + role + "'}";
    }
}
