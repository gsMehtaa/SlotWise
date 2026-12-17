import java.time.LocalDate;
import java.time.LocalTime;

public class Booking {

    private String customerName;
    private Service service;
    private LocalDate bookingDate;
    private LocalTime bookingTime;
    private String bookingStatus;


    public Booking(String customerName, Service service, LocalDate bookingDate, LocalTime bookingTime, String bookingStatus){
        this.customerName = customerName;
        this.service = service;
        this.bookingDate = bookingDate;
        this.bookingTime = bookingTime;
        this.bookingStatus = bookingStatus;
    }
    public void displayBooking(){
        System.out.println("Customer Name: " + customerName);
        System.out.println("Service: " + service.getName()) ;
        System.out.println("Time: " + bookingTime + ", " + bookingDate);
        System.out.println("Booking: " + bookingStatus);
    }
    public LocalTime getEndTime() {

        // Your implementation goes here
        /*
        Usage:
        1. Retrieve the booking's starting time from bookingTime.
        2. Retrieve the service's duration using service.getDuration().
        3. Add the duration to the starting time.
        4. Return the resulting LocalTime.
         */
    }

}
