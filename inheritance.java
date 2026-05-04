import java.util.*;
// import bank;

class Shape{
    String colour;
    public void area{
        System.out.println("Display Area");
    }
}

class Triangle extends Shape{
    public void area(int l,int h){
        system.out.println(1/2*l*h);
    }

}

class EquilateralTriangle extends Triangle{
      public void area(int l,int h){
        system.out.println(1/2*l*h);
    }
}

class Circle extends Shape{
    public void area(int r){
        system.out.println((3.14)*r*r);
    }
}
public class inheritance{
    public static void main(String[] args){
    Triangle t1 = new Triangle();
    t1.colour = "red";

    bank.Account account1 = new bank.Account();
    account1.name = "customer 1";
  
}
}