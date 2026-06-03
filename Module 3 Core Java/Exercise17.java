class Exercise17{
    public static void main(String args[]){
        Car obj = new Car();
        obj.make="Audi";
        obj.model = "A4";
        obj.year = 2020;
        obj.displayDetails();

    }
}
class Car{
     String model;
     int year;
     String make;
    public  void displayDetails(){
        System.out.println(model);
        System.out.println(year);
        System.out.println(make);
    }
}