package pulkasclinic;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


@SuppressWarnings("unused")
public class Clinic {
    private final Pulka manager;
    private  Sickboy mainPatient;
    private List <Nurse> nursePool;
    private final List <Nurse> activeNurses;
    private List <Children> otherPatients;
    private int visitorCameToday;
    private int visitorsRejectedToday;
    private  int angryPulkaEvents;
    private int originalVisitorCount = 0;
    private final Random random = new Random();

    public Clinic (){
        this.manager = new Pulka("Pulka");
        this.mainPatient = null;
        this.nursePool = new ArrayList<>();
        this.activeNurses = new ArrayList<>();
        this.otherPatients = new ArrayList<>();
        this.visitorCameToday = 0;
        this.visitorsRejectedToday = 0;
        this.angryPulkaEvents = 0;

        System.out.println("Clinic created with " + 0 +
                " active nurses and " + 0 + " nurses in pool.");
    }

    public Clinic(Sickboy Patient) {
        this();
        this.mainPatient = Patient;
        System.out.println("Clinic created with patient: " +  mainPatient.getName());
    }

    public Pulka getManager() {
        return manager;
    }

    public void addPatient(Sickboy patient1) {
        System.out.println(" Patient "  +   patient1.getName()  +    " admitted.");
    }

    public Sickboy getMainPatient() {
        return mainPatient;
    }

    public List<Nurse> getNursePool() {
        return nursePool;
    }

    public List<Nurse> getActiveNurses() {
        return activeNurses;
    }

    public List<Children> getOtherPatients() {
        return otherPatients;
    }

    public int getVisitorCameToday() {
        return visitorCameToday;
    }

    public int getVisitorsRejectedToday() {
        return visitorsRejectedToday;
    }

    public int getAngryPulkaEvents() {
        return angryPulkaEvents;
    }
    public void incrementAngryEvents() {
        this.angryPulkaEvents++;
        System.out.println("🔥 Angry events counter: " + this.angryPulkaEvents);
    }

    public Nurse getNurseByRole(String childrenObserver) {
        return null;
    }


    //Setters
    public void setMainPatient(Sickboy Patient) {
        this.mainPatient = Patient;
        System.out.println("Main patient "   + Patient.getName()   +   " admitted.");
    }


    public void addOtherPatients(Children child) {
        if (child != null && !otherPatients.contains(child)) {
            otherPatients.add(child);
            System.out.println("Child "  + child.getName() + " add to clinic");
        }
    }

    public void setNursePool(List<Nurse> nursePool) {
        this.nursePool = nursePool;
    }

    public void setOtherPatients(List<Children> otherPatients) {
        this.otherPatients = otherPatients;
    }

    public void setVisitorCameToday(int visitorCameToday) {
        this.visitorCameToday = visitorCameToday;
    }

    public void setVisitorsRejectedToday(int rejected) {
        this.visitorsRejectedToday = rejected;
    }


    public void assignToActive(Nurse nurse) {
        if (nurse == null) {
            return;
        }

        if (nursePool.contains(nurse)) {
            activeNurses.add(nurse);
            nursePool.remove(nurse);
            System.out.println("Nurse_"  +  nurse.getNurseId()  +  " moved to active duty.");
            return;
        }

        System.out.println("Cannot assign: Nurse_"   +   nurse.getNurseId()   +  " not in pool.");

    }

    public void addNurse(Nurse nurse) {
        if (nurse != null) {
            nursePool.add(nurse);
            System.out.println("Nurse "  + nurse.getName()  +   " added to pool.");
        }
    }

    public void returnToPool(Nurse nurse) {
        if (nurse == null){
            return;
        }

        if (activeNurses.contains(nurse)) {
            activeNurses.remove(nurse);
            nursePool.add(nurse);
            System.out.println("Nurse_ "   + nurse.getName()   +   " returned to pool");
        }
    }
    public Nurse getActiveNurse(int nurseId) {
        for (Nurse nurse : activeNurses) {
            if (nurse.getNurseId() == nurseId) {
                return nurse;
            }
        }
        return null;
    }

    public void setAngryPulkaEvents(int angryPulkaEvents) {
        this.angryPulkaEvents = angryPulkaEvents;
    }

    public Nurse getBestAvailableNurse() {
        List<Nurse> allNurses = new ArrayList<>();
        allNurses.addAll(nursePool);
        allNurses.addAll(activeNurses);

        if (allNurses.isEmpty()) {
            return null;
        }

        List<Nurse> availableNurse = allNurses.stream()
                .filter(n -> n.getStressLevel() < 80)
                .filter(nurse -> nurse.getDaysUntilCanWork() == 0)
                .toList();

        if (availableNurse.isEmpty()) {
            return null;
        }
        Random random =  new Random();
        return availableNurse.get(random.nextInt(availableNurse.size()));
    }

    public  boolean didVisitorsComeToday() {
        return visitorCameToday > 0;
    }

    public void simulateDailyVisitors(){
        Random random = new Random();
        this.originalVisitorCount = random.nextInt(100) < 40 ? random.nextInt(5) + 1 : 0;
        this.visitorCameToday = this.originalVisitorCount;
    }

    public int getOriginalVisitorCount() {
        return originalVisitorCount;
    }

    public void endOfDay() {
        if (mainPatient != null) {
            int decay = 5 + random.nextInt(10);
            int newComfort = Math.max(0, mainPatient.getComfortLevel() - decay);
            mainPatient.setComfortLevel(newComfort);
            System.out.println("   🌙 Overnight comfort decay: -" + decay + "(: " + newComfort + ")");
        }

        for (Nurse nurse : activeNurses) {
            if (nurse.getStressLevel() > 50) {
                int recovery = 10 + random.nextInt(10);
                nurse.setStressLevel(Math.min(100, nurse.getStressLevel() - recovery));
                System.out.println("  " + nurse.getName() + " stress recovery: -" + recovery + " (now: " + nurse.getStressLevel() + ")");
            }
        }
        for (Nurse nurse : activeNurses) {
            nurse.setStressLevel(Math.min(100, nurse.getStressLevel() + 10));
        }
    }

    public void rotateNurse(Nurse nurse) {
        if (!activeNurses.contains(nurse)) {
            activeNurses.remove(nurse);
            nursePool.add(nurse);
            System.out.println("Nurse_ " + nurse.getName() + " rotated back to pool.");


            if (activeNurses.size() < 3 && !nursePool.isEmpty()) {
                Nurse replacement = getBestAvailableNurse();
                if (replacement != null && !activeNurses.contains(replacement)) {
                    nursePool.remove(replacement);
                    activeNurses.add(replacement);
                    System.out.println("Nurse_ " + replacement.getName() + " brought in as replacement.");
                }
            }

        } else {
            System.out.println("Nurse_ " + nurse.getNurseId() + " is not active.");
        }
    }
    public void displayStatus() {
        System.out.println("\n=== CLINIC STATUS ===");
        System.out.println("Main Patient: " + (mainPatient != null ? mainPatient.getName() : "None"));
        System.out.println("Active Nurses: " + activeNurses.size());
        System.out.println("Nurses in Pool: " + nursePool.size());
        System.out.println("Other Children: " + otherPatients.size());
        System.out.println("Visitors Today: " + visitorCameToday);
        System.out.println("Visitors Rejected: " + visitorsRejectedToday);
        System.out.println("Pulka Angry Events: " + angryPulkaEvents);
        System.out.println("===================\n");

        if (mainPatient != null) {
            System.out.println("Patient Comfort: " + mainPatient.getComfortLevel());
            System.out.println("Patient Mood: " + mainPatient.getCurrentMood());
        }
    }

}

