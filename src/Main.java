import java.util.*;

class UniversitySystem {
    public static void main(String[] args) {
        Instructor teacher = new Instructor("Dr.Nadia", 38, "Marketing");
        Course javaCourse = new Course("java programming");

        Student s1 = new Undergraduate("Pascale", 22, "678", "Java Programming");
        Student s2 = new Graduate("Divine", 23, "675", "Java Programming");

        javaCourse.addStudent(s1);
        javaCourse.addStudent(s2);

        System.out.println(teacher);
        System.out.println(javaCourse);
    }
}
