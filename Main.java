public class Main {
    public static void main(String[] args) {
        Guest guest = new Guest("Юра", "Евтушенко", "234123", "+38068746321", "evtushenko@example.com");
        Room room = new Room(101, "Люкс", "Premium", 1500.0);
        Booking booking = new Booking("2024-06-16", "2024-06-26", "Юра Евтушенко", 101, "Заброньовано");
        Staff staff = new Staff("Максим Глечик", "Адміністратор", "09:00-18:00", "+380976564321");
        Service service = new Service("Сніданок", "Континентальний", 200.0);
        Payment payment = new Payment("2024-06-16", 4500.0, "Юра Евтушенко", "Карта");

        System.out.println(guest);
        System.out.println(room);
        System.out.println(booking);
        System.out.println(staff);
        System.out.println(service);
        System.out.println(payment);
    }
}
