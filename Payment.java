public class Payment {
    private String date;
    private double amount;
    private String guestName;
    private String method;

    public Payment(String d, double a, String gName, String m) {
        date = d;
        amount = a;
        guestName = gName;
        method = m;
    }

    public String toString() {
        return "Payment: " + guestName + ", " + amount + " (" + method + "), Date: " + date;
    }
}
