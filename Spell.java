
class S{
    private String s;
    private String s1;
    public int a;


    public  S(){
        this.s = "Unknown";
        this.s1 = "Mysterious";
    }

public  S(String a){
        this.s = a;
        this.s1 = "Freezing";
    }
    public S(String a,String b){
        this.s = a;
        this.s1 = b;
    }

     public void printSpell(){

        System.out.println(s+" spell is  "+s1);
    }
    public void printSpell(String a,String b){
        this.s=a;
        this.s1 =b;

        System.out.println(a+" spell is  "+b);
    }

    public void updateInfo(int n ){
        this.a=n;
       System.out.println(s+" spell requirs  "+ n +" wands of power");
    }

    public void updateInfo(String ss,String sss ){
        this.s=ss;
        this.s1 = sss;
        printSpell();
    }

     public void updateInfo(String ss){
        this.s=ss;
        printSpell();
    }




}
public class Spell{
    public static void main(String[] args){
        S expelliarmus = new S();
        S lumos = new S("Lumos","Illuminating");
        S petrificus = new S("Petrificus Totalus");

        expelliarmus.printSpell();
        lumos.printSpell();
        petrificus.printSpell();
        expelliarmus.updateInfo("Stupefy");
        lumos.updateInfo(5);
        petrificus.updateInfo("Imperio","Controlling");

        expelliarmus.printSpell();
        petrificus.printSpell();

    }
}