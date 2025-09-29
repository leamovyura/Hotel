public class Booking {
    private String startDate;
    private String endDate;
    private String guestName;
    private int roomNumber;
    private String status;

    public Booking(String sd, String ed, String gName, int rNum, String st) {
        startDate = sd;
        endDate = ed;
        guestName = gName;
        roomNumber = rNum;
        status = st;
    }

    public String toString() {
        return "Booking: " + guestName + " (" + roomNumber + "), " + startDate + " - " + endDate + ", " + status;
    }
}
