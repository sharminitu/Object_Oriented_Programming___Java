public class oopps{

    static void fullthrotte(){
        System.out.println("This car is ");
    }
    static void speed(int speed){
        System.out.println("Max Speed is :  "+speed);
    }
    public static void main(String[] args ){

        oopps mycar = new oopps();
        oopps mycar2 = new oopps();

        mycar.fullthrotte();
        mycar.speed(200);

        mycar2.fullthrotte();
        mycar2.speed(500);

    }
}