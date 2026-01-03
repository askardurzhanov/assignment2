import models.*;
import java.util.ArrayList;
import java.util.Collections;

public class MyApplication {

    public static void main(String[] args) {
        ArrayList<Person> list = new ArrayList<>();

        list.add(new Student("Ringo", "Starr", 2.1));
        list.add(new Employee("John", "Lennon", "Manager", 27045.78));
        list.add(new Student("Paul", "McCartney", 3.5));
        list.add(new Employee("George", "Harrison", "Developer", 50000));

        Collections.sort(list);

        printData(list);
    }

    public static void printData(Iterable<Person> people) {
        for (Person p : people) {
            System.out.println(p + " earns " + String.format("%.2f", p.getPaymentAmount()) + " tenge");
        }
    }
}
