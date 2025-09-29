public class Room {
    private int number;
    private String type;
    private String category;
    private double price;

    public Room(int num, String t, String cat, double pr) {
        number = num;
        type = t;
        category = cat;
        price = pr;
    }

    public String toString() {
        return "Room " + number + " (" + type + ", " + category + "), Price: " + price;
    }
}
