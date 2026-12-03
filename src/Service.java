public class Service {

    private String name;
    private int duration;
    private double price;

    public Service(String name, int duration, double price){
        this.name = name;
        this.duration = duration;
        this.price = price;
    }

    public String getName(){
        return name;
    }
    public int getDuration(){
        return duration;
    }

    public void displayInfo(){
        System.out.println("Service: " + name);
        System.out.println("Duration: " + duration + " minutes");
        System.out.println("Price: $" + price);

    }

}


