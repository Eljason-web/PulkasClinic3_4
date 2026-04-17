package pulkasclinic;

@SuppressWarnings("unused")
public class UninterestingStoryException extends Exception {

    public UninterestingStoryException() {
        super();
    }

    public UninterestingStoryException(String message) {
        super(message);
    }

    public UninterestingStoryException(String message, Throwable cause) {
        super(message, cause);
    }

    public UninterestingStoryException(Throwable cause) {
        super(cause);
    }

    public static UninterestingStoryException storyTooBoring(String nurseName, String boyName) {
        return new UninterestingStoryException(
            String.format("%s tells a boring story. %s: 'This is not interesting!'", nurseName, boyName)
        );
    }

    public static UninterestingStoryException storyRepetitive(String nurseName, String boyName) {
        return new UninterestingStoryException(
            String.format("%s tells the same story again. %s: 'I've heard this before!'", nurseName, boyName)
        );
    }

    public static UninterestingStoryException poorStorytellingSkill(String nurseName) {
        return new UninterestingStoryException(String.format("%s struggles to tell a compelling story. The boy loses interest.", nurseName)
        );
    }

    public static  UninterestingStoryException wrongStrongForMood (String nurseName, String boyName, Mood boyMood) {
        return new UninterestingStoryException(
            String.format("%s tells a cheerful story, but %s is feeling  %s and doesn't respond.",
                    nurseName, boyName, boyMood)
        );
    }
}
