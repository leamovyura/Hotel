public class Service {
    private String name;
    private String type;
    private double price;

    public Service(String n, String t, double pr) {
        name = n;
        type = t;
        price = pr;
    }

    public String toString() {
        return "Service: " + name + " (" + type + "), Price: " + price;
    }
}
