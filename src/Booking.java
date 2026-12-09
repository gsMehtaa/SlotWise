import java.util.SplittableRandom;

public class Booking {

    private String customerName;
    private String Service;
    private int bookingDate;
    private int bookingTime;
    private String bookingStatus;


    public Booking(String customerName, String Service, int bookingDate, int bookingTime, String bookingStatus){
        this.customerName = customerName;
        this.Service = Service;
        this.bookingDate = bookingDate;
        this.bookingTime = bookingTime;
        this.bookingStatus = bookingStatus;

    }
    public void makeAppt(){

    }
}
