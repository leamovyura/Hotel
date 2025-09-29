public class Staff {
    private String name;
    private String position;
    private String schedule;
    private String phone;

    public Staff(String n, String p, String sch, String ph) {
        name = n;
        position = p;
        schedule = sch;
        phone = ph;
    }

    public String toString() {
        return "Staff: " + name + ", " + position + ", " + schedule + ", " + phone;
    }
}
