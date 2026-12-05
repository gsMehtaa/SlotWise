public class Service {

    private String name;
    private int duration;
    private double price;


    public Service(String name, int duration, double price){

        if(duration <= 0 && price < 0){
            throw new IllegalArgumentException("DURATION AND PRICE CANNOT BE NEGATIVE");
        }
        if(duration <=0){
            throw new IllegalArgumentException("Duration must be longer than 0!");
        }
        if(price < 0){
            throw new IllegalArgumentException("Price cannot be negative!");
        }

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


