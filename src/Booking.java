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
        System.out.println("Service: " + service.getName() + " (" +service.getDuration()+ " minutes)") ;
        System.out.println("Time: " + bookingTime + ", " + bookingDate);
        System.out.println("Booking: " + bookingStatus);
    }
    public LocalTime getEndTime() {
        int duration = service.getDuration();
        return bookingTime.plusMinutes(duration);
    }

}
