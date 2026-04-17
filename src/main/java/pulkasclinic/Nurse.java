package pulkasclinic;

import java.util.Random;

@SuppressWarnings("unused")
public class Nurse {
    private String name;
    private int stressLevel;
    private int reportsGiven;
    private static int nextId = 1;
    private  int nurseId;
    private boolean isInObservation;
    private  int storytellingSkill;
    private int daysUntilCanWork = 0;


    public Nurse(String name) {

        this.name = name;
        this.nurseId = nextId++;
        this.stressLevel = 0;
        this.reportsGiven = 0;
        this.storytellingSkill = 50 + (int)(Math.random() * 50);
    }

    public int getDaysUntilCanWork() {
        return daysUntilCanWork;
    }

    public void setDaysUntilCanWork(int daysUntilCanWork) {
        this.daysUntilCanWork = daysUntilCanWork;
    }

    public void decrementCooldown() {
        if (daysUntilCanWork > 0) {
            daysUntilCanWork--;
        }
    }

    public String getName() {
        return name;
    }

    public int getNurseId() {
        return nurseId;
    }

    public int getStressLevel() {
        return stressLevel;
    }

    public int getReportsGiven() {
        return reportsGiven;
    }

    public static int getNextId() {
        return nextId;
    }

    public boolean isInObservation() {
        return isInObservation;
    }

    public int getStorytellingSkill() {
        return storytellingSkill;
    }



    public Nurse(boolean isInObservation) {
        this.isInObservation = isInObservation;
    }

    public Nurse(int storytellingSkill) {
        this.storytellingSkill = storytellingSkill;
    }


    public void setStressLevel(int stressLevel) {
        if (stressLevel > 100) {
            this.stressLevel = 100;
        } else{
            this.stressLevel = Math.max(this.stressLevel - 5, 0);
        }
    }



    public String tellStory(Sickboy patient) {
        Random random = new Random();
        int quality = random.nextInt(100);

        String outcome;
        int comfortChange;
        int stressChange;

        if (quality < 20) {
            outcome = "😴 " + name + " tells a boring story...";
            comfortChange = -10 + random.nextInt(6);
            stressChange = 10 + random.nextInt(10);
        } else if (quality < 80) {
            outcome = "😊 " + name + " tells a good story!";
            comfortChange = 10 + random.nextInt(11);
            stressChange = -5;
        } else {
            outcome = "🌟 " + name + " tells an AMAZING story!";
            comfortChange = 20 + random.nextInt(11);
            stressChange = -10;
        }

        System.out.println(outcome);

        int newComfort = patient.getComfortLevel() + comfortChange;
        newComfort = Math.max(0, Math.min(100, newComfort));
        patient.setComfortLevel(newComfort);

        this.stressLevel = Math.max(0, Math.min(100, this.stressLevel + stressChange));

        System.out.println("  -> Patient comfort "   +  (comfortChange >= 0 ? " + " : "") + comfortChange + "(now: " + patient.getComfortLevel() + ")");
        System.out.println("  -> Nurse stress " +  (stressChange >= 0 ? " + " : "") + stressChange + "(now: "   +  this.stressLevel   + ")");

        if (quality < 20) {
            return "BORING";
        } else if (quality < 80) {
            return "GOOD";
        } else {
            return "AMAZING";
        }
    }


    public void report () {
        this.reportsGiven++;
        System.out.println(" Nurse_"  +  nurseId  +   " reports  to  Pulka");

        System.out.println("  -> Total reports: " + reportsGiven);
    }


    public void scream () {
        this.stressLevel = Math.min(100, this.stressLevel + 15);

        System.out.println(" Nurse_"   +  nurseId  +    " screams  in  frustration!");

        System.out.println("  -> Stress +15 (now: " + this.stressLevel + ")");
    }




    @Override
    public String toString() {
        return "Nurse{" +
                "Id=" + nurseId +
                ", name='" + name + '\'' +
                ", stressLevel=" + stressLevel +
                ", reportsGiven=" + reportsGiven +
                '}';
    }
}
