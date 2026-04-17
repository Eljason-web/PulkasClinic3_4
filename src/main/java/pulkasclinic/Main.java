package pulkasclinic;
@SuppressWarnings("unused")

public class Main {
    public static void main(String[] args) {
        Pulka director = new Pulka("Pulka");
        Clinic clinic = new Clinic();
        Sickboy timmy = new Sickboy("Timmy", 50);
        clinic.setMainPatient(timmy);



        Children child1 = new Children("Johnny", 8);
        Children child2 = new Children("Sarah", 6);
        clinic.addOtherPatients(child1);
        clinic.addOtherPatients(child2);

        Nurse nurse1 = new Nurse("Nurse_1");
        Nurse nurse2 = new Nurse("Nurse_2");
        Nurse nurse3 = new Nurse("Nurse_3");

        clinic.addNurse(nurse1);
        clinic.addNurse(nurse2);
        clinic.addNurse(nurse3);

        director.manageClinic(clinic);
    }
}
