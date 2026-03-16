package assessment_app;

public class SpeechTimer {

    private final long allottedTimeMillis;   // total allowed time in ms
    private long startTime;                  // timestamp when started
    private long elapsedTimeMillis;          // how long the timer ran
    private boolean running;

    // Color card flags
    private boolean greenCard = false;
    private boolean yellowCard = false;
    private boolean redCard = false;

    // Constructor takes minutes
    public SpeechTimer(int allottedMinutes) {
        this.allottedTimeMillis = allottedMinutes * 60L * 1000L;
        this.elapsedTimeMillis = 0;
        this.running = false;
    }

    // Start the timer
    public void start() {
        if (!running) {
            startTime = System.currentTimeMillis();
            running = true;

            System.out.println("Start!");
        }
    }

    // Stop the timer and finalize elapsed time
    public void stop() {
        if (running) {
            long endTime = System.currentTimeMillis();
            elapsedTimeMillis = endTime - startTime;
            running = false;
            checkThresholds();

            System.out.println("Stop!");
            System.out.println("Time remaining: " + this.getRemainingFormatted());
            System.out.println("Total elapsed time: " + this.getElapsedFormatted());
        }
    }

    // Used by Swing Timer to update elapsed time live
    public void updateElapsedFromUI(long elapsedMillis) {
        this.elapsedTimeMillis = elapsedMillis;
    }

    // Expose start time for UI calculations
    public long getStartTimeForUI() {
        return startTime;
    }

    // Threshold logic
    public void checkThresholds() {
        long remaining = getRemainingMillis();

        if (!greenCard && remaining <= 2 * 60_000L) {
            greenCard = true;
        }
        if (!yellowCard && remaining <= 1 * 60_000L) {
            yellowCard = true;
        }
        if (!redCard && remaining <= 0) {
            redCard = true;
        }
    }

    // Returns which threshold is currently active
    public String getThresholdStatus() {
        if (redCard) return "RED";
        if (yellowCard) return "YELLOW";
        if (greenCard) return "GREEN";
        return "NONE";
    }

    // Allotted time in minutes
    public int getAllottedMinutes() {
        return (int)(allottedTimeMillis / 1000 / 60);
    }

    // Elapsed time in ms
    public long getElapsedMillis() {
        return elapsedTimeMillis;
    }

    // Remaining time in ms
    public long getRemainingMillis() {
        long remaining = allottedTimeMillis - elapsedTimeMillis;
        return Math.max(remaining, 0);
    }

    // Formatted elapsed time (mm:ss)
    public String getElapsedFormatted() {
        long seconds = elapsedTimeMillis / 1000;
        long minutes = seconds / 60;
        seconds %= 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    // Formatted remaining time (mm:ss)
    public String getRemainingFormatted() {
        long remaining = getRemainingMillis() / 1000;
        long minutes = remaining / 60;
        long seconds = remaining % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

}
