import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

/** Saves and loads a park in one UTF-8, pipe-separated text file. */
public final class ParkFileManager {
    private ParkFileManager() {
    }

    /** Saves a park after its operations have stopped; returns false on failure. */
    public static boolean save(ThemePark park, String fileName) {
        if (park == null || fileName == null || fileName.trim().isEmpty()) {
            System.out.println("File: save failed; park or file name is missing.");
            return false;
        }
        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(fileName), StandardCharsets.UTF_8))) {
            writeLine(writer, "PARK|1");
            for (Attraction attraction : park.getAttractions()) {
                String type = attraction instanceof Ride ? "RIDE" : "SHOW";
                writeLine(writer, "ATTRACTION|" + type + "|" + attraction.getId() + "|"
                        + textField(attraction.getName()) + "|" + attraction.getCapacity()
                        + "|" + attraction.getCycleCount());
                if (attraction.getOperator() != null) {
                    writeLine(writer, "OPERATOR|" + attraction.getId() + "|"
                            + staffFields(attraction.getOperator()));
                }
                if (attraction instanceof Ride) {
                    Ride ride = (Ride) attraction;
                    String inspection = "INSPECTION|" + ride.getId() + "|"
                            + textField(ride.getLastInspectionResult());
                    if (ride.getInspector() != null) {
                        inspection += "|" + staffFields(ride.getInspector());
                    }
                    writeLine(writer, inspection);
                }
                for (Visitor visitor : attraction.getQueue()) {
                    writeLine(writer, "QUEUE|" + attraction.getId() + "|" + visitorFields(visitor));
                }
                for (Visitor visitor : attraction.getHistory()) {
                    writeLine(writer, "HISTORY|" + attraction.getId() + "|" + visitorFields(visitor));
                }
            }
        } catch (IOException exception) {
            System.out.println("File: save failed for " + fileName + ": " + exception.getMessage());
            return false;
        }
        System.out.println("File: park saved to " + fileName);
        return true;
    }

    /**
     * Loads a new park, skipping bad records with line-number messages.
     * A missing file returns an empty park; read errors retain records already read.
     */
    public static ThemePark load(String fileName) {
        ThemePark park = new ThemePark();
        if (fileName == null || fileName.trim().isEmpty()) {
            System.out.println("File: load failed; file name is missing.");
            return park;
        }
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                new FileInputStream(fileName), StandardCharsets.UTF_8))) {
            if (!"PARK|1".equals(reader.readLine())) {
                System.out.println("File: load failed at line 1; expected PARK|1 header.");
                return park;
            }
            String line;
            int lineNumber = 1;
            int badRecords = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                try {
                    loadRecord(park, line.split("\\|", -1));
                } catch (IllegalArgumentException exception) {
                    badRecords++;
                    System.out.println("File: skipped bad record at line " + lineNumber
                            + ": " + exception.getMessage());
                }
            }
            System.out.println("File: loaded " + park.getAttractions().size() + " attraction(s) from "
                    + fileName + "; skipped " + badRecords + " bad record(s).");
        } catch (IOException exception) {
            System.out.println("File: load failed for " + fileName + ": " + exception.getMessage()
                    + "; retaining valid records already read.");
        }
        return park;
    }

    private static void loadRecord(ThemePark park, String[] fields) {
        String type = fields[0];
        if ("ATTRACTION".equals(type)) {
            requireFields(fields, 6);
            int capacity = Integer.parseInt(fields[4]);
            int cycles = Integer.parseInt(fields[5]);
            Attraction attraction;
            if ("RIDE".equals(fields[1])) {
                attraction = new Ride(fields[2], fields[3], capacity);
            } else if ("SHOW".equals(fields[1])) {
                attraction = new Show(fields[2], fields[3], capacity);
            } else {
                throw new IllegalArgumentException("Unknown attraction type: " + fields[1]);
            }
            attraction.restoreCycleCount(cycles);
            if (!park.registerAttraction(attraction)) {
                throw new IllegalArgumentException("Attraction registration rejected: " + fields[2]);
            }
        } else if ("OPERATOR".equals(type)) {
            requireFields(fields, 6);
            Staff staff = readStaff(fields, 2);
            Attraction attraction = findRequired(park, fields[1]);
            if (attraction.getOperator() != null) {
                throw new IllegalArgumentException("Operator already assigned: " + fields[1]);
            }
            attraction.assignOperator(staff);
        } else if ("QUEUE".equals(type) || "HISTORY".equals(type)) {
            requireFields(fields, 6);
            Visitor visitor = new Visitor(fields[2], fields[3], Integer.parseInt(fields[4]), fields[5]);
            Attraction attraction = findRequired(park, fields[1]);
            if ("QUEUE".equals(type)) {
                attraction.addToQueue(visitor);
            } else {
                attraction.addToHistory(visitor);
            }
        } else if ("INSPECTION".equals(type)) {
            if (fields.length != 3 && fields.length != 7) {
                throw new IllegalArgumentException("INSPECTION needs 3 or 7 fields.");
            }
            Attraction attraction = findRequired(park, fields[1]);
            if (!(attraction instanceof Ride)) {
                throw new IllegalArgumentException("Inspection target must be a ride.");
            }
            Staff inspector = fields.length == 7 ? readStaff(fields, 3) : null;
            ((Ride) attraction).restoreInspection(fields[2], inspector);
        } else {
            throw new IllegalArgumentException("Unknown record type: " + type);
        }
    }

    private static Attraction findRequired(ThemePark park, String id) {
        Attraction attraction = park.findAttraction(id);
        if (attraction == null) {
            throw new IllegalArgumentException("Unknown attraction ID: " + id);
        }
        return attraction;
    }

    private static void requireFields(String[] fields, int expected) {
        if (fields.length != expected) {
            throw new IllegalArgumentException(fields[0] + " needs " + expected
                    + " fields; found " + fields.length + ".");
        }
    }

    private static Staff readStaff(String[] fields, int start) {
        return new Staff(fields[start], fields[start + 1],
                Integer.parseInt(fields[start + 2]), fields[start + 3]);
    }

    private static String staffFields(Staff staff) throws IOException {
        return staff.getId() + "|" + textField(staff.getName()) + "|" + staff.getAge()
                + "|" + textField(staff.getRole());
    }

    private static String visitorFields(Visitor visitor) throws IOException {
        return visitor.getId() + "|" + textField(visitor.getName()) + "|" + visitor.getAge()
                + "|" + textField(visitor.getTicketType());
    }

    // Keep the simple file format unambiguous instead of silently splitting field values.
    private static String textField(String value) throws IOException {
        if (value.contains("|") || value.contains("\n") || value.contains("\r")) {
            throw new IOException("Text fields must not contain | or line breaks.");
        }
        return value;
    }

    private static void writeLine(BufferedWriter writer, String line) throws IOException {
        writer.write(line);
        writer.newLine();
    }
}
