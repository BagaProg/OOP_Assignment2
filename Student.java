public class Student extends Person {
    private static final double SCHOLARSHIP = 36660.00;
    private double gpa;

    public Student() {
    }
    public Student(String name, String surname, double gpa) {
        super(name, surname);
        setGpa(gpa);
    }
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    public double getGpa() {
        return gpa;
    }
    @Override
    public String getPosition() {
        return "Student";
    }

    @Override
    public double getPaymentAmount() {
        return gpa > 2.67 ? SCHOLARSHIP : 0;
    }

    @Override
    public int compareTo(Person other) {
        return Double.compare(getPaymentAmount(), other.getPaymentAmount());
    }

    @Override
    public String toString() {
        return "Student: " + super.toString();
    }
}
