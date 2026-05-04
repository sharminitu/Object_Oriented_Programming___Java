class BasicProgramming{
    
        public String languageName ;
        public String creator;

        public void setData(String x,String y){
            this.languageName = x;
            this.creator = y;
        }
        public void display(){
            System.out.println(this.languageName+" Programming");
        }
}

class Java extends BasicProgramming{


double version;
public void setJavaData(double version){
    this.version = version;
}
    
    public void display(){
        System.out.println(this.languageName+" Programming");
    }
}

class Python extends BasicProgramming{
    public void display(){
        System.out.println(this.languageName+" Programming");
    }
}
public class Programming{
    public static void main(String[] args){

        BasicProgramming p1 = new BasicProgramming();
        Java p2 = new Java();
        Python p3 = new Python();

    p1.setData("Basic","Unknown");
    p2.setData("Java","UnKnown");
    p3.setData("Python","Unknown");
        p1.display();
        p2.display();
        p3.display();
    }
}


