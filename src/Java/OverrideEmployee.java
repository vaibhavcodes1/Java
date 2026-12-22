package Java;
class Employeee{
    void Salary(){
        System.out.println("Employee salary is unknown");
    }
}
class Manager extends Employeee {
    @Override
    void Salary() {
        System.out.println("Manager Salary:" + 80000);
    }
}
class Developer extends Employeee{
    @Override
    void Salary(){
        System.out.println("Developer Salary:"+60000);
    }

       }
       class Intern extends Employeee{
    void Salary(){
        System.out.println("Intern Salary:15000");
    }
       }

public class OverrideEmployee {
    public static void main(String[] args){
        Employeee e1 = new Manager();
        Employeee e2 = new Developer();
        Employeee e3 = new Intern();
        e1.Salary();
        e2.Salary();
        e3.Salary();
    }
}
