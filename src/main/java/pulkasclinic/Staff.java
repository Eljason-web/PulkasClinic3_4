package pulkasclinic;

@SuppressWarnings("unused")
public record Staff(String name, int staffId) {

    @Override
    public String toString() {
        return "Staff{" +
                "name='" + name + '\'' +
                ", staffId=" + staffId +
                '}';
    }
}

