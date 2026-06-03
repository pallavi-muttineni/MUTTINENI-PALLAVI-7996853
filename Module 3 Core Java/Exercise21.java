import java.util.Scanner;
class Exercise21{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age:");
        int age = sc.nextInt();
        try {
            if(age<18){
                throw new InvalidAgeException("Age must be 18 or above");
            }
            System.out.println("Valid age.You are elgible");
        }
        catch(InvalidAgeException e){
            System.out.println("Exception: "+ e.getMessage());
        }
    }
}
class InvalidAgeException extends Exception{
    public InvalidAgeException(String message){
    super(message);
}
}