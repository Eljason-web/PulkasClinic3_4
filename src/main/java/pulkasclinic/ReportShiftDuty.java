package pulkasclinic;
@SuppressWarnings("unused")
public enum ReportShiftDuty {

    MORNING("Morning Report", "9:00 AM", "First report of the day"),
    MIDDAY("Midday Report", "12:00 PM", "Second report - checks progress"),
    EVENING("Evening Report", "5:00 PM", "Final report - end of day summary");

    private final String displayName;
    private final String time;
    private final String description;
    private boolean completed;

    ReportShiftDuty(String displayName, String description, String time) {
        this.completed = false;
        this.displayName = displayName;
        this.description = description;
        this.time = time;

    }

    public String getDisplayName() {
        return displayName;
    }

    public String getTime() {
        return time;
    }

    public String getDescription() {
        return description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void completed() {
        this.completed = true;
        System.out.println("✓" + displayName + "(" + time + ") Completed");
    }

    public void reset() {
        this.completed = false;
    }

    public ReportShiftDuty getNext() {
        return switch (this) {
            case MORNING -> MIDDAY;
            case MIDDAY -> EVENING;
            default -> MORNING;
        };
    }

    public boolean isTimeForReport(String currentTime) {
        return this.time.equals(currentTime);
    }

    @Override
    public String toString() {
        return "ReportShiftDuty{" +
                "displayName='" + displayName + '\'' +
                ", time='" + time + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
