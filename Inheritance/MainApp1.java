package Inheritance;

class parent{

    void eyecolor(){
        System.out.println("Eyees clr browen");
    }
}
class child  extends parent{

}
public class MainApp1 {
    public static void main(String[] args) {
        child c = new child();
        c.eyecolor();

    }
}
