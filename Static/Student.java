package Static;

public class Student {
    String name;
    int id;

    static String university = "DIU";

    Student(String n, int I){
        name = n;
        id = I;
    }

    void DisplayInfo(){
        System.out.println("Name: " + name);
        System.out.println("Id: " + id);
        System.out.println("University: " + university);
    }
}