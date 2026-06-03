import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
class Exercise{
    public static void main(String args[]){
        try{
            BufferedReader reader = new BufferedReader(new FileReader("file.txt"));
            String line;
            System.out.println("Contents of file.txt : ");
            while((line= reader.readLine()) != null){
                System.out.println(line);
            }
            reader.close();
        }
        catch (IOException e){
            System.out.println("An error occured while reading the file.");
            e.printStackTrace();
        }
    }
}