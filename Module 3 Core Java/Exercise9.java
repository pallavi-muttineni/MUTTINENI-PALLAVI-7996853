import java.util.Scanner;
class Exercise9{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks out of 100");
        int marks = sc.nextInt();
        if(marks>=90 && marks <=100){
        System.out.println("It is A grade");
        }
        else if(marks>=80 && marks <=89){
        System.out.println("It is B grade");
        }
        else if(marks>=70 && marks <=79){
        System.out.println("It is C grade");
        }
        else if(marks>=60 && marks <=69){
        System.out.println("It is D grade");
        }
        else{
        System.out.println("It is F grade");
        }
    }
}