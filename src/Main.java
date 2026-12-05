public class Main {

    public static void main(String[] args){

        try{

        Service haircut = new Service("Haircut", -3, -21);
            System.out.println("haircut duration: " + haircut.getDuration());

        } catch(IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("System continues to run!");





    }

}

