
class Student{
    String name;
    int age;

    public void PrintInfo(name){
        System.out.println(name);
        System.out.println(this.age);
    }

 public void PrintInfo(){
        System.out.println(this.name);
        System.out.println(this.age);
    }
 public void PrintInfo(){
        System.out.println(this.name);
        System.out.println(this.age);
    }


    Student(){//nonparameterised constructor
        System.out.println("Constructor called");
    }

    Student(String name,int age){//parameterised constructor
        this.name = name;
        this.age = age;
    }

    Student(Student s2){
        this.name = s2.name;
        this.age = s2.age;
    }

}

public class Students{
    public static void main(String args[]){
         Student s = new Student();
        Student s1 = new Student("aman",23);
        Student s2 = new Student(s1);

        s1.name = "Sharmin";
        s1.age = 22;

        s1.PrintInfo();
    }
}