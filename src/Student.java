public class Student extends person {
    private String studentID;
    private String course;
    public Student( String name,int age,String studentID, String course) {
super(name,age);
        this.studentID = studentID;
        this.course = course;
    }

    public Student() {
    }

    public String getStudentID() {
        return studentID;
    }
    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }
    public String getCourse() {
        return course;
    }
    public void setCourse(String course) {
        this.course = course;
    }
    public double calculateGPA(){
        return 0.0;
    }
    public String toString(){
        return super.toString()+ "ID:" +studentID+",Course:"+course;
    }
    }





