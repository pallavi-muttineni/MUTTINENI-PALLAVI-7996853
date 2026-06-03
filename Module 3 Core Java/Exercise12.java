class Exercise12{
    public static int operation(int a,int b){
        System.out.println("This sum is from method of two integer type of parameters");
        return a + b;
    }
    public static double operation(double a, double b){
        System.out.println("This is sum from method of two double type of parameters");
        return a + b;
    }
    public static int operation(int a,int b, int c){
        System.out.println("This sum is from method of three integer type of parameters");
        return a+b+c;
    }
    public static void main(String args[]){
        int res1 = operation(10,20);
        System.out.println(res1);
        double res2 = operation(10.0,20.0);
        System.out.println(res2);
        int res3 = operation(10,20,30);
        System.out.println(res3);


    }
}