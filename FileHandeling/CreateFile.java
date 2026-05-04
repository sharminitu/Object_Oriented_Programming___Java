package FileHandeling;
import java.io.File;
public class CreateFile {
    public static void main(String[] args) {
        File dir = new File("ss");
        dir.mkdir();
        String dir_location = dir.getAbsolutePath();
        System.out.println(dir_location);
        System.out.println(dir.getName());
        
        if(dir.delete()){System.out.println("folder delete");
    }
    }
}
