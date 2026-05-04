package FileHandeling;
import java.io.File;
public class CreateFile1 {
    
    public static void main(String[] args) {
        File dir = new File("person");
        dir.mkdir();

        File file1 = new File("Student.txt");
        File file2 = new File("Teacher.txt");


        try{

             file1.createNewFile();
             file2.createNewFile();

             System.out.println("Files are created");
        }
        catch(Exception e){
            System.out.println(e);
        }

        if(file1.exists()){
            System.out.println("File1 exisits");

            file2.delete();

            if(file2.exists()){
                System.out.println("File exsist");
            }
            else{
                System.out.println("File Not exsist");
            }
        }

    }
}
