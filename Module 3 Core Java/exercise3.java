import java.util.Scanner;
class exercise3{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number for verifying even or odd");
        int x = sc.nextInt();
        if(x%2==0||x ==0){
            System.out.println("Entered number is an even");
        }

        else {
            System.out.println("Entered number is an odd");
        }
    }
}