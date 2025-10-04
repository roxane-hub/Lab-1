public class Graduate extends Student {
    public Graduate(String name,int age,String studentId,String course) {
        super(name,age,studentId,course);
    }
    @Override
    public double calculateGPA() {
        return 4.0;
    }
}
