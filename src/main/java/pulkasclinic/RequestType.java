package pulkasclinic;

public enum RequestType {
    BETTER_STORIES("These stories are boring! I want better ones!"),
    MORE_COMFORT("Begins to behave uncomfortably to the sudden change in the current nurse's stories"),
    WANT_VISITORS("asks why doesn't anyone visit me anymore");


    private final String description;

    RequestType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
