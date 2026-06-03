class Exercise18{
    public static void main(String args[]){
        Animal obj = new Animal();
        obj.makeSound();
        Dog obj1 = new Dog();
        obj1.makeSound();
    }
}
class Animal{
    public void makeSound(){
    System.out.println("Animal Sounds");
    }
}
class Dog extends Animal{
    public void makeSound(){
    System.out.println("Bark");
    }
}