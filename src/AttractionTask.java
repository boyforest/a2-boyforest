/** Runs a fixed number of cycles for one attraction on a worker thread. */
public final class AttractionTask implements Runnable {
    private final Attraction attraction;
    private final int cycles;

    /** Creates a task for an attraction and a positive number of cycles. */
    public AttractionTask(Attraction attraction, int cycles) {
        if (attraction == null) {
            throw new IllegalArgumentException("Task attraction must not be null.");
        }
        if (cycles <= 0) {
            throw new IllegalArgumentException("Task cycle count must be positive.");
        }
        this.attraction = attraction;
        this.cycles = cycles;
    }

    /** Executes the cycles; each attraction is owned by one worker while running. */
    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        System.out.println(threadName + ": started " + attraction.getName());
        for (int index = 0; index < cycles; index++) {
            attraction.runCycle();
        }
        System.out.println(threadName + ": finished " + attraction.getName());
    }
}
