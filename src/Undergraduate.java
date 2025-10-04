public class Undergraduate extends Student {
    public Undergraduate(String name, int age,String studentID,String course) {
        super(name, age, studentID, course);
    }
    @Override
    public double calculateGPA() {
        return 3.5;
    }
}
