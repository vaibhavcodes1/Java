package Java;
class College{
    //Static variable.
    static String CollegeName="XYZ College";
    //Instance variable.
    int Student_id;
    String StudentName;

    College(int Student_id, String StudentName){
        this.Student_id = Student_id;
        this.StudentName = StudentName;
    }
    void details(){
        System.out.println("CollegeName="+CollegeName);
        System.out.println("Student_id="+Student_id);
        System.out.println("StudentName="+StudentName);
        System.out.println("----------------------------------");
    }
}
public class StaticandInstance {
    public static void main(String[] args){
        College c1 = new College(101,"Shampi");
        College c2 = new College(102,"Kaushik");
        College c3 = new College(103,"Jet");

        c1.details();
        c2.details();
        c3.details();
    }
}
