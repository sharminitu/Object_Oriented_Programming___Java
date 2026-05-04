class animal{
    public void animalsound(){
        System.out.println("The animal  make  a  sound");
    }
}
class dog extends animal{
    public void animalsound(){
        System.out.println("dog  is say  bow bow");
    }
}

class pig extends dog{
    public void animalsound(){
        System.out.println("pig  is say  bow bow");
    }
}
public class Mainn{
    public static void main(String[] args){
        animal myanimal = new animal();
        animal mydog = new dog();
        dog mypig = new pig();

        myanimal.animalsound();
        mydog.animalsound();
        mypig.animalsound();

    }
}