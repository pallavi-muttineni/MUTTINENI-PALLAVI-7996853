import java.util.Scanner;
import java.util.Random;
class Exercise10{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        int num = r.nextInt(100)+1;
        int x = 0;
        System.out.println("Enter a number to step into game");
        while( x != num){
        x = sc.nextInt();   
        if(x > num)
        System.out.println("Feedback : You have entered big number ");
        else if(x < num)
        System.out.println("Feedback : You have entered small number");
        else
        System.out.println("You have guessed Correct number");
        
        }
    }
}