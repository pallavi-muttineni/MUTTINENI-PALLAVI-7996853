import java.util.Scanner;
class Exercise13{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Positive number for a fibanocci digit");
        int n = sc.nextInt();
        int res = fibonacci(n);
        System.out.println(res);
    }
    public static int fibonacci(int n){
    if(n==0)
    return 0;
    else if(n==1)
    return 1;
    else{
        return  fibonacci(n-1)+ fibonacci(n-2);
    } 
}
}