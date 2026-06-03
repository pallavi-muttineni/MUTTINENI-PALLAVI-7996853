import java.util.*;
class Exercise27{
    public static void main(String args[]){
        List<String> list = new ArrayList<>();
        list.add("Harshitha");
        list.add("Hari");
        list.add("Harsha");
        System.out.println("Before sorting");
        System.out.println(list);
        Collections.sort(list,(a,b)->a.compareTo(b));
        System.out.println("\nAfter sorting");
        System.out.println(list);
    }
}