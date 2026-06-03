import java.util.Scanner;
class Exercise14{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        System.out.println("Enter length of an array");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("Enter the elements for array");
        for(int i=0;i<n;i++){
        a[i]  = sc.nextInt();
        sum += a[i];
    }
    System.out.println("The sum of array of  the elements is : " + sum);
    System.out.println("The average of an array of the elements is : "+ ((double)sum/n));
    }
}