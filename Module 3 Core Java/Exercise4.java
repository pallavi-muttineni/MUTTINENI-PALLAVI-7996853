import java.util.Scanner;
class Exercise4{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an year for checking whether it is leap year or not");
        int year = sc.nextInt();
        if(((year % 4 == 0) && (year % 100 != 0 ))|| (year % 400 == 0)){
            System.out.println("It is a leap year");
        }
        else{
            System.out.println("It is not a leap year");
        }
    }
}