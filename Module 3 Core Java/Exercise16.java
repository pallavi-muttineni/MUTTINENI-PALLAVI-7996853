import java.util.Scanner;
class Excercise16{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String to check for a palindrome");
        String str = sc.nextLine();
        str = str.toLowerCase();
        str = str.replaceAll("[^a-z0-9]","");
        
        StringBuilder sb = new StringBuilder(str);
        String reversed = sb.reverse().toString();
        if(str.equals(reversed))
        System.out.println("It is a Palindrome");
        else
        System.out.println("It is not a palindrome");

    }
}