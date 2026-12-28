public abstract class Person implements Payable, Comparable<Person> {
    private static int counter = 0;
    private final int id;
    private String name;
    private String surname;

    public Person() {
        id = ++counter;
    }
    public Person(String name, String surname) {
        this();
        setName(name);
        setSurname(surname);
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setSurname(String surname) {
        this.surname = surname;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return this.name;
    }
    public String getSurname() {
        return this.surname;
    }
    public abstract String getPosition();

    @Override
    public String toString() {
        return id + ". " + name + " " + surname;
    }
}
