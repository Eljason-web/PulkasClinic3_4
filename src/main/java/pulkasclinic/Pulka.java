package pulkasclinic;

import java.util.Random;

import java.util.ArrayList;
import java.util.List;

@SuppressWarnings({"unused"})

public class Pulka {
    private Sickboy sickboy;
    private final List<Nurse> availableNurse;
    private final List<Nurse> activeNurse;
    private Mood mood;
    private int daysWithoutVisitors;
    private final Random random = new Random();

    public Pulka(String name) {
        this.sickboy = null;
        this.availableNurse = new ArrayList<>();
        this.activeNurse = new ArrayList<>();
        this.mood = Mood.CALM;
        this.daysWithoutVisitors = 0;
    }

    public Pulka(Sickboy sickboy, List<Nurse> availableNurse, List<Nurse> activeNurse, Mood mood, int daysWithoutVisitors) {
        this.sickboy = sickboy;
        this.availableNurse = availableNurse;
        this.activeNurse = activeNurse;
        this.mood = mood;
        this.daysWithoutVisitors = daysWithoutVisitors;
    }


    public Sickboy getSickboy() {
        return sickboy;
    }


    public void setSickboy(Sickboy sickboy) {
        this.sickboy = sickboy;
    }

    public List<Nurse> getAvailableNurse() {
        return availableNurse;
    }

    public Mood getMood() {
        return mood;
    }

    public void setMood(Mood mood) {
        this.mood = mood;
    }

    public void addNurseToPool(Nurse nurse) {
        this.availableNurse.add(nurse);
        System.out.println("Nurse"  +  nurse.getName() +  " added  to  pool.");
    }

    public List<Nurse> getActiveNurse() {
        return activeNurse;
    }

    public void manageClinic (Clinic clinic) {
        if (clinic == null) {
            System.out.println("Pulka: 'There is no clinic to manage!'");
            return;
        }

        System.out.println("\n  ╔════════════════════════════════════════════════════════════╗");
        System.out.println("  ║                 PULKA BEGINS MANAGING THE CLINIC           ║");
        System.out.println("  ╚════════════════════════════════════════════════════════════╝");

        boolean visitorsCame = random.nextBoolean();

        for (int day = 1; day <= 7; day++) {
            System.out.println("\n═══════════ DAY " + day + " ═══════════");

            int visitorCount = clinic.getVisitorCameToday();
            clinic.simulateDailyVisitors();
            if (!clinic.didVisitorsComeToday()) {
                daysWithoutVisitors++;
                System.out.println("⚠️  No visitors today. Days without: " + daysWithoutVisitors);

                if (daysWithoutVisitors >= 3) {
                    try {
                        throw NoVisitorsException.noVisitorsCame("Pulka");
                    } catch (NoVisitorsException e) {
                        System.out.println(e.getMessage());
                        clinic.incrementAngryEvents();
                    }

                }
            } else {
                daysWithoutVisitors = 0;
                System.out.println("✅ Visitors came today! (" + visitorCount + " visitors)");
                System.out.println("  Pulka: 'Go away! You're disturbing storytime!'");
                clinic.setVisitorsRejectedToday(visitorCount);
                clinic.setVisitorCameToday(0);
            }

            while (clinic.getActiveNurses().size() < 3 && !clinic.getNursePool().isEmpty()) {
                Nurse nurseToAssign = clinic.getNursePool().get(0);
                clinic.assignToActive(nurseToAssign);
            }


            while (clinic.getActiveNurses().size() < 3 && !clinic.getNursePool().isEmpty()) {
                Nurse nurseToAssign = clinic.getNursePool().get(0);
                clinic.assignToActive(nurseToAssign);
            }

            if (day % 2 == 0 && !clinic.getActiveNurses().isEmpty()) {
                Nurse nurseToRotate = clinic.getActiveNurses().get(0);
                clinic.rotateNurse(nurseToRotate);
                System.out.println(" " + nurseToRotate.getName() + " rotated back to pool.");
            }

            String[] shifts = {"MORNING", "LUNCH", "EVENING"};
            Nurse childNurses = clinic.getNurseByRole("CHILDREN_OBSERVER");

            for (String shift : shifts) {

                Random random = new Random();
                int comfortVariation = random.nextInt(5) - 2;

                System.out.println("\n [" + shift + "] Shift Report:");
                System.out.println("   Active nurses: " + clinic.getActiveNurses().size());

                System.out.println("   Patient comfort: " + clinic.getMainPatient().getComfortLevel());
                int currentComfort = clinic.getMainPatient().getComfortLevel() + comfortVariation;
                currentComfort = Math.max(0,Math.min(100, currentComfort));
                System.out.println("  Patient comfort: " + currentComfort);

                if (!clinic.getOtherPatients().isEmpty()) {
                    System.out.println("  other children: " + clinic.getOtherPatients().size());
                    String[] childStatuses = {"Sleeping well", "Playing quietly", "Resting", "Reading a book", "Eating snacks"};

                    for (Children child : clinic.getOtherPatients()) {
                        String status = childStatuses[random.nextInt(childStatuses.length)];
                        System.out.println("  - " + child.getName() + "(age" + child.getAge() + "): " + status);
                    }
                } else {
                    System.out.println("  other children: 0 (none admitted)");
                }

                if (!shift.equals("Evening")) {
                    System.out.println("\n    Storytelling Section: ");
                    Nurse storyteller = clinic.getBestAvailableNurse();

                    if (storyteller != null && clinic.getMainPatient() != null) {
                        for (int storyNum = 1; storyNum <= 3; storyNum++) {
                            String result = storyteller.tellStory(clinic.getMainPatient());

                            if ("BORING".equals(result)) {
                                System.out.println("   Pulka: 'Terrible story! " + storyteller.getName() + "  is fired!");
                                clinic.returnToPool(storyteller);
                                storyteller.setDaysUntilCanWork(2);

                                Nurse replacement = null;
                                if (!clinic.getNursePool().isEmpty()) {
                                    replacement = clinic.getNursePool().get(0);
                                }

                                if (replacement != null && replacement != storyteller) {
                                    clinic.assignToActive(replacement);
                                    System.out.println("   " + replacement.getName() + " brought in as a new replacement.");
                                }
                            }
                        }
                    } else {
                        System.out.println("    No nurse available for storytelling!");
                    }
                }
            }

            try {
                Thread.sleep(800);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            clinic.endOfDay();
            clinic.displayStatus();
        }
        System.out.println("\n  ╔════════════════════════════════════════════════════════════╗");
        System.out.println("  ║                 PULKA FINISHES THE WEEK                    ║");
        System.out.println("  ╚════════════════════════════════════════════════════════════╝\n");
    }

    public void assignNurseToDuty(Nurse nurse) {
        this.availableNurse.remove(nurse);
        this.activeNurse.add(nurse);
        System.out.println("Nurse"   + nurse.getName() +   " assigned to duty.");
    }

    public void fireNurse(Nurse nurse){
        this.activeNurse.remove(nurse);
        System.out.println("Nurse " +  nurse.getName()  +  " has been fired.");
    }


    public void evaluateNurse(Nurse nurse, int comfortLevel) {
        System.out.println("\n === Evaluating "  + nurse.getName()  + "===");
        if (comfortLevel < 30) {
            System.out.println(" Comfort level too low!  Consider replacing nurse");
        } else {
            System.out.println(" Nurse is performing well.");
        }
    }
}


