package ExceptionHandeling;

public class ExceptionDemo {
    public static void main(String[] args) {

        try{
        int x =10;
        int y =0;
        int res = x/y;

        System.out.println(res);
        }catch(ArithmeticException e){
            System.out.println("Exception :"+e);
        }

        System.out.println("last line of the program");
    }
}
