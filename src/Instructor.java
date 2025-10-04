public class Instructor extends person{
    private String department;
    public Instructor(String name,int age,String department){
        super(name,age);
        this.department=department;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public String toString(){
        return super.toString()+", department:"+department;
    }
}
