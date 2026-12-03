public class Main {

    public static void main(String[] args){
        Service haircut = new Service("Haircut", 30, 25.00);
        Service beardTrim = new Service("Beard Trim", 15, 12.00);
        Service both = new Service("Haircut + Beard", 45, 40);

        String serviceHair = haircut.getName();
        int duration = haircut.getDuration();

        String serviceBeard = beardTrim.getName();
        int beardduration = beardTrim.getDuration();


        System.out.println(serviceHair + " takes " + duration + " mins.");
        System.out.println(serviceBeard + " takes " + beardduration + " mins.");

    }

}

