class Exercise19{
    public static void main(String args[]){
     Guitar obj = new Guitar();
     obj.play();
     Piano obj1 = new Piano();
     obj1.play();
    }
}
interface Playable{
    void play();
}
class Guitar implements Playable{
    public void play(){
        System.out.println("Guitar Playing");
    }
}
class Piano implements Playable{
    public void play(){
        System.out.println("Piano playing");
    }
}