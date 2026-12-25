
import java.time.LocalDate;
import java.time.LocalTime;

public class Main {

    public static void main(String[] args) {

        Service haircut = new Service("Haircut", 30, 25.00);


        Booking booking = new Booking(
                "Alex",
                haircut,
                LocalDate.of(2026, 12, 15),
                LocalTime.of(10, 30),
                "Confirmed"
        );
        System.out.println();
        System.out.println("Booking created successfully!");
        System.out.println("Ends at: " + booking.getEndTime());
    }
}
