import java.util.*;
class Exercise25{
    public static void main(String args[]){
        HashMap<Integer,String> students = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of students : ");
        int n = sc.nextInt();
        sc.nextLine();
        for(int i=0;i<n;i++){
            System.out.println("Enter student ID : ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter student names : ");
            String name = sc.nextLine();
            students.put(id,name);
        }
        System.out.println("\n Enter Students ID to search : ");
        int searchId = sc.nextInt();
        if(students.containsKey(searchId)) {
            System.out.println("Student Name : "+students.get(searchId));
        }
        else 
        System.out.println("Student ID not found.");


    }
}