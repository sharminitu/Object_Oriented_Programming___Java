package OOP.java;

public class Main {
    public static void main(String[] args) {
        Teacher t1 = new Teacher();
        t1.name = "ss";
        t1.gender= "female";
        t1.phn = 48390543;

        System.out.println("name :",t1.name);
        System.out.println("Gender :",t1.gender);
        System.out.println("phn:",t1.phn);
        

        t1.display();
    }
    
}
