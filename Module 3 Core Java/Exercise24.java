import java.util.*;
class Exercise24{
    public static void main(String args[]){
        ArrayList<String> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of names want to insert in arraylist");
        int n = sc.nextInt();
        sc.nextLine();
        for(int i=0;i<n;i++){
            System.out.println("Enter " + (i+1) + " student name : ");
            String name = sc.nextLine();
            students.add(name);
        }
        System.out.println("\nThe followiing are the names you have entered");
        for(String name : students){
            System.out.println(name);
        }

    }
}