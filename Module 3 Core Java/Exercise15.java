import java.util.Scanner;
class Exercise15{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string for reversing it");
        String str = sc.next();
        // Using String builder
        StringBuilder sb = new StringBuilder(str);
        System.out.println(sb.reverse());
        // Using loop
        for(int i=str.length()-1;i>=0;i--){
            System.out.print(str.charAt(i));
        }
    }
}