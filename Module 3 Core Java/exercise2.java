import java.util.Scanner;
class exercise2{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a value : ");
        int a = sc.nextInt();
        System.out.println("Enter b value : ");
        int b = sc.nextInt();
        System.out.println("Choose an operation : add or sub or mul or div");
        String opr = sc.next();
        switch(opr){
            case "add" : System.out.println("The addition of two numbers is : "+ (a+b));
            break;
            case "sub" : System.out.println("The subtraction of two numbers is : "+ (a-b));
            break;
            case "mul" : System.out.println("The multiplication of two numbers is :"+ (a*b));
            break;
            case "div" : System.out.println("The division of two numbers is : "+ (a/b));
            break;
            default : System.out.println("Choose valid operation!");
        }
    }
}