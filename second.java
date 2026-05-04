public class second{
    int model_year;
    String model_name;

    public second(int yr,String s){
        this.model_name = s;
        this.model_year = yr;
    }
    public static void main(String[] args){
        second mycar = new second(5,"Toyta");
        second mycar2 = new second(7,"volvo");

    System.out.println(mycar.model_year+" "+mycar.model_name);

    System.out.println(mycar2.model_year+" "+mycar2.model_name);
    }
}