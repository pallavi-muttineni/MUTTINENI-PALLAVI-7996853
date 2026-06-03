import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class Exercise22{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string :");
        String str = sc.nextLine();
        try{
            FileWriter writer = new FileWriter("file.txt");
            writer.write(str);
            writer.close();
            System.out.println("Data has been written to file.txt successfully.");
        }
        catch (IOException e){
            System.out.println("An error occured while writing into the file.");
            e.printStackTrace();
        }

    }
}