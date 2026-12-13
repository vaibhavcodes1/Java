package Java;
class Student{
    String Name;
    int Age;
    float Marks;

    Student(String Name, int Age,float Marks) {
        this.Name = Name;
        this.Age = Age;
        this.Marks = Marks;
    }
        void printdisplay() {
            System.out.println("Name:" + Name);
            System.out.println("Age=" + Age);
            System.out.println("Marks:" + Marks);
        }
        }
public class Student_details {
    public static void main(String[] args){
        Student s1 = new Student("Virax",19,82.40f);
        Student s2 = new Student("Krish",22,91.44f);
        Student s3 = new Student("Newton",56,99.12f);
        System.out.println("---------------------FIRST STUDENT DETAILS-----------------");
        s1.printdisplay();
        System.out.println("---------------------SECOND STUDENT DETAILS-----------------");
        s2.printdisplay();
        System.out.println("---------------------THIRD STUDENT DETAILS-----------------");
        s3.printdisplay();
    }
}
