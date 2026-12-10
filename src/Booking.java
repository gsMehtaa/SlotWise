import java.time.LocalDate;
import java.time.LocalTime;

public class Booking {

    private String customerName;
    private Service service;
    private LocalDate bookingDate;
    private LocalTime bookingTime;
    private String bookingStatus;


    public Booking(String customerName, Service service, int bookingDate, int bookingTime, String bookingStatus){
        this.customerName = customerName;
        this.service = service;
        this. = bookingDate;
        this.bookingTime = bookingTime;
        this.bookingStatus = bookingStatus;

    }

}
