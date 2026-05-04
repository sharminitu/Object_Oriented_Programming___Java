package FileHandeling;

import java.io.FileNotFoundException;
import java.util.Formatter;
import java.util.Scanner;

public class ReadFile {
    public static void main(String[] args) {

        try{

         Formatter formatter = new Formatter("C:/Users/SHARMIN SULTANA/Desktop/JAVA/Student.txt");
        formatter.format("%s %s\r\n","101","Sharmin");
         formatter.format("%s %s\r\n","103","Itu");
        String Id,Name;
        Scanner sc = new Scanner(System.in);
        System.out.println("How many Student : ");
        int n = sc.nextInt();

        for(int i=1;i<=n;i++){
            System.out.println("Enter Student  ID and Name :");

            Id = sc.next();
            Name = sc.next();

             formatter.format("%s %s\r\n",Id,Name);
        }

          formatter.close();
    }

        catch(FileNotFoundException e){
            System.out.println(e);
        }

    }
}
