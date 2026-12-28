import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

public class main {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();

        people.add(new Student("Baken", "Bakzhan", 3.23));
        people.add(new Student("Eren", "Yeger", 2.66));
        people.add(new Employee("Beker", "Tugan", "unemployee", 0));
        people.add(new Employee("Max", "Maxbetov", "kriptomillioner", 142250000.0));

        Collections.sort(people);
        printData(people);
    }
    public static void printData(Iterable<Person> people) {
        for (Person p : people) {
            System.out.printf(Locale.US, "%s earns %.2f tenge%n", p, p.getPaymentAmount());
        }
    }
}
