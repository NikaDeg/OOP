import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args){
        Person person1 = new Person("Helen", 20, "Helsinki");
        Person person2 = new Person("Lisa", 48, "Espoo");
        Person person3 = new Person("Pekka", 13, "Vantaa");

        List<Person> persons = new ArrayList<>(Arrays.asList(person1, person2, person3));
        persons.sort((p1, p2) -> Integer.compare(p1.getAge(), p2.getAge()));

        //persons.sort(Comparator.comparingInt(Person::getAge));

        persons.forEach(System.out::println);

        persons.removeIf(p -> !p.getCity().equals("Espoo"));

        persons.forEach(System.out::println);
    }
}
