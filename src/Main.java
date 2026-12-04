public class Main {

    public static void main(String[] args){
        Service haircut = new Service("Haircut", -21, 25.00);
        Service beardTrim = new Service("Beard Trim", 15, 12.00);
        Service both = new Service("Haircut + Beard", 45, 40);

        System.out.println("haircut duration: " +haircut.getDuration());




    }

}

