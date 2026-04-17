package pulkasclinic;
@SuppressWarnings("unused")
public class NoVisitorsException extends  Exception {

    public NoVisitorsException(){
        super();
    }

    public NoVisitorsException(String message) {
        super(message);
    }

    public NoVisitorsException(String message, Throwable cause) {
        super(message, cause);
    }

    public NoVisitorsException(Throwable cause) {
        super(cause);
    }

    public static NoVisitorsException boyRejectedVisitor(String visitorName, String boyName) {
        return new NoVisitorsException(
                String.format("%s: 'Go away! You're disturbing my story_time!' _ %s rejected %s", boyName, boyName, visitorName)
        );
    }

    public static NoVisitorsException  noVisitorsCame(String pulkaName) {
        return new NoVisitorsException(
                String.format("%s is terribly angry! None of his comrades came to visit him today.", pulkaName)
        );
    }

    public static NoVisitorsException visitorDuringStory_time(String visitorName, String boyName) {
        return new NoVisitorsException(
                String.format("%s arrived during story_time. %s: 'You're disturbing me!'", visitorName, boyName)
        );
    }
}
