public class Guest {
    private String firstName;
    private String lastName;
    private String passportId;
    private String phone;
    private String email;

    public Guest(String fn, String ln, String pid, String ph, String em) {
        firstName = fn;
        lastName = ln;
        passportId = pid;
        phone = ph;
        email = em;
    }

    public String toString() {
        return "Guest: " + firstName + " " + lastName + ", " + passportId + ", " + phone + ", " + email;
    }
}
