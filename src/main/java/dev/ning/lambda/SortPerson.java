package dev.ning.lambda;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SortPerson {
    // Inner record, enum and interface are explicitly STATIC
    public record Person(String firstName, String lastName) {
        @Override
        public String toString() {
            return firstName + " " + lastName;
        }
    }

    private List<Person> people;

    public void initPeople() {
        people = new ArrayList<>(List.of(
                new Person("Bob", "Kelly"),
                new Person("Jane", "Doe"),
                new Person("John", "Cena"),
                new Person("Alice", "Doe")
        ));
    }

    // Inner anonymous class
    Comparator<Person> sortFirstNames = new Comparator<Person>() {
        @Override
        public int compare(Person o1, Person o2) {
            return o1.firstName.compareTo(o2.firstName);
        }
    };

    // Inner interface
    private interface PersonComparator<T> extends Comparator<T> {
        int compareFirstName(T p1, T p2);
    }

    Comparator<Person> sortNames = new PersonComparator<>() {

        @Override
        public int compare(Person o1, Person o2) {
            var res =  o1.lastName.compareTo(o2.lastName);
            return res == 0 ? compareFirstName(o1, o2) : res;
        }

        @Override
        public int compareFirstName(Person p1, Person p2) {
            return p1.firstName.compareTo(p2.firstName);
        }
    };

    public List<Person> sort() {
            // people.sort(sortFirstNames);
            people.sort(sortNames);
            people.sort((p1, p2) -> p1.lastName.compareTo(p2.lastName));
            return people;
    }

}
