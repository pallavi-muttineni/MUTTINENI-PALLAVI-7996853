import java.util.List;
import java.util.stream.Collectors;

record Person(String name, int age) {}

public class Exercise29 {
    public static void main(String args[]) {

        Person p1 = new Person("John", 25);
        Person p2 = new Person("Alice", 18);
        Person p3 = new Person("Bob", 30);
        System.out.println("Person Records:");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        List<Person> people = List.of(p1, p2, p3);
        List<Person> filteredPeople = people.stream()
                                            .filter(person -> person.age() > 20)
                                            .collect(Collectors.toList());

        System.out.println("\nPeople older than 20:");
        filteredPeople.forEach(System.out::println);
    }
}