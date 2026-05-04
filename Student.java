class Studentss{
    String name;
    int age;

    public void PrintINfo(){
        System.out.println(this.name);
         System.out.println(this.age);
    }


    Studentss(){
            System.out.println("constructor called");
    }

     Studentss(String name,int age){
        this.name = name;
        this.age = age;

            System.out.println("constructor called");
    }

     Studentss(Studentss s2){
        this.name = s2.name;
        this.age = s2.age;

    }
}
public class Student{
    public static void main(String args[]){
         Studentss s1 = new Studentss("sharmin",66);
       
        Studentss s2 = new Studentss(s1);
        // s1.name = "ssshhhhhsss";
       
        // s1.age= 7988;

        s1.PrintINfo();
         s2.PrintINfo();
    }
}