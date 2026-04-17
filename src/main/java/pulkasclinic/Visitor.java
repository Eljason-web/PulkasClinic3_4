package pulkasclinic;

@SuppressWarnings("unused")
public class Visitor {
    private String name;
    private int arrivalTime;


    public Visitor (String name, int arrivalTime){
        this.name = name;
        this.arrivalTime = arrivalTime;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(int arrivalTime) {
        this.arrivalTime = arrivalTime;
    }
}


