abstract class Animal{
    abstract void walk();

    Animal(){
        System.out.println("You are creating a new Animal");
    }
    public void eat(){
        System.out.println("Animal eats");
    }
}

class Hourse extends Animal{

    Hourse(){
        System.out.println("Create a hourse");
    }
    public void walk(){
        System.out.println("Walks on 4 legs");
    }
}

class Chicken extends Animal{
    public void walk(){
        System.out.println("walks on 2 leges");
    }
}
public class Abstruction{
    public static void main(String args[]){
       Hourse horse = new Hourse();
       horse.walk();
       horse.eat();

    //    Animal animal = new Animal();
    //    animal.walk();
    }
}