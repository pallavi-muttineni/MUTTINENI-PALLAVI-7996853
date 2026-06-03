import java.util.Scanner;
class Exercise11{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number for its factorial value");
        int x = sc.nextInt();
        int fact = 1;
        if(x==0 || x==1)
        System.out.println("The factorial of " + x + " is : 1");
        else{
            for(int i=1;i<=x;i++){
                fact *=  i;
            }
            System.out.println("The factorial of " + x + " is : " + fact);
        }
    }
}