interface Animal {
    int eyes = 2;
    public void walk();
}
class Horse implements Animal{
    public void  walk(){
        System.out.println("walk on 4 lages");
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