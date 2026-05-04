

class Adress{//Has a relationShip
    String city;
    String state;

    void Displayaddress(){
         System.out.println("City :"+city);
        System.out.println("State :"+state);
    }
}
class Student {
    String name;
    int roll;

    Adress addr = new Adress();
    Student(String s1,int r){
        this.name= s1;
        this.roll = r;

    }

    void printDetails(){
        System.out.println("Name :"+name);
        System.out.println("Roll :"+roll);
    }
}
public class Mainapp1 {
    public static void main(String[] args) {
        Strudent s1 = new = Student("Sharmin",101);
        s1.printDetails();
    }
}
