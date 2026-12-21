package Java;
class Studentt{
    private String name;
    private int rollno;
    private int marks;

    Studentt(String name, int rollno, int marks){
        this.name = name;
        this.rollno = rollno;
        setMarks(marks);
    }
    public void setName(String name){
        this.name = name;
    }
    public void setRollno(int rollno){
        this.rollno = rollno;
    }
    public void setMarks(int marks){
        if(marks>100 || marks<0) throw new IllegalArgumentException("Invalid Input");
        this.marks = marks;
    }
    public void Display(){
        System.out.println("Student Name:"+name);
        System.out.println("Student rollno:"+rollno);
        System.out.println("Student marks:"+marks);

        if(marks>=90){
            System.out.println("A Grade");
        }
        else if(marks>=75){
            System.out.println("B Grade");
        }
        else if(marks>=60){
            System.out.println("C Grade");
        }
        else if(marks>=35){
            System.out.println("D Grade");
        }
        else{
            System.out.println("Fail");
        }
        System.out.println("------------------------------------------");
    }

    public String getName(){
        return name;
    }
    public int getRollno(){
        return rollno;
    }
    public int getMarks(){
        return marks;
    }
}
public class StudentManagement {
    public static void main(String[] args){
        Studentt s1 = new Studentt("Rahul",1,55);
        Studentt s2 = new Studentt("Kunal",2,99);
        s1.Display();
        s2.Display();

    }
}
