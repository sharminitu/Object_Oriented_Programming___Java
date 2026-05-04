class Pen {
    String colour;
    String type;//bolpoint,jelpen
    public void write(){
        System.out.println("writing Something");
        
    }

    public void printColour(){
        System.out.println(this.colour);
    }
}

class Student{
    String name;
    int age;

    public void PrintInfo(){
        System.out.println(this.name);
        System.out.println(this.age);
    }

}
public class opps{
    public static void main(String args[]){
        Pen pen1 = new Pen();
        pen1.colour = "blue";
        pen1.type = "gel";

        Pen pen2 = new Pen();
        pen2.colour = "black";
        pen2.type = "ballpoint";

        pen1.printColour();
        pen2.printColour();

        pen1.write();
    }
}


public class Student{
    public static void main(String args[]){
        Student s1 = new Student();
        s1.name = "Sharmin";
        s1.age = "22";

        s1.printInfo();
    }
}