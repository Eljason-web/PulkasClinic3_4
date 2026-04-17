package pulkasclinic;

import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unused")
public class Sickboy {
    private final String name;
    private int comfortLevel;
    private Mood currentMood;
    private final List<String> storiesHeard;
    private boolean expectingVisitors;

    public Sickboy(String name, int comfortLevel){
        this(name, comfortLevel, new ArrayList<>());
    }


    public Sickboy(String name, int comfortLevel, List<String> storiesHeard){
        this.name = name;
        this.comfortLevel = comfortLevel;
        this.currentMood = Mood.CALM;
        this.storiesHeard = storiesHeard;
        this.expectingVisitors = false;
    }


    public String getName() {
        return name;
    }

    public int getComfortLevel() {
        return comfortLevel;
    }

    public Mood getCurrentMood() {
        return currentMood;
    }

    public List<String> getStoriesHeard() {
        return storiesHeard;
    }

    public boolean isExpectingVisitors() {
        return expectingVisitors;
    }

    public void setComfortLevel(int comfortLevel) {
        if (comfortLevel > 100) {
            this.comfortLevel = 100;
        }else this.comfortLevel = Math.max(comfortLevel, 0);
    }

    public Sickboy(Mood currentMood, List<String> storiesHeard) {
        this("Unknown", 50, storiesHeard);
    }


    public void receiveVisitor(Visitor visitor) {
        System.out.println("\n-- Visitor Arrives ---");

        if (comfortLevel > 60) {
            System.out.println("The boy notice... " + visitor.getName() + " is here. ");
            System.out.println("But he's feels calm at the moment...");
        } else {
            System.out.println("The boy is already restless for bad stories...");
            System.out.println("He sees " + visitor.getName() + " and shorts: ");
            System.out.println("' LEAVE ME ALONE!!! You're disturbing my story time!'");

            comfortLevel = Math.max(0, comfortLevel - 20);

            if (expectingVisitors) {
                comfortLevel -= 15;
                currentMood = Mood.LONELY_AND_CONFLICTED;
                System.out.println("(He feels guilty within for sending them away)");
            }

            System.out.println("(The nurses sigh - and begins to get frustrated again)");
        }
    }

    public void makeRequests(RequestType request){
        System.out.println("\n" + name + "makes a request: " + request.getDescription());
        switch (request) {
            case BETTER_STORIES:
                System.out.println("'These stories are boring! I want better ones!'");


                break;// This triggers a nurse replacement

            case MORE_COMFORT:
                System.out.println("Begins to scream uncomfortably to change current nurse's story");
                break;

            case WANT_VISITORS:
                System.out.println("'Why doesn't anyone visit me anymore");
                expectingVisitors = true;
                break; // but when they shows up (tragic)

        }
    }


    
        @Override
        public String toString() {
            return "Sickboy{" +
                    "name='" + name + '\'' +
                    ", comfortLevel=" + comfortLevel +
                    '}';
        }
    }