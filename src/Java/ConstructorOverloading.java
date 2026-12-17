package Java;
class Employee{
    String EmployeeName;
    double EmployeeSalary;

    Employee(String EmployeeName){
        this.EmployeeName = EmployeeName;
        this.EmployeeSalary = 150000;
    }
    Employee(String EmployeeName, double EmployeeSalary){
        this.EmployeeName = EmployeeName;
        this.EmployeeSalary = EmployeeSalary;
    }
    void Output(){
        System.out.println("EmplyeeName="+EmployeeName);
        System.out.println("EmployeeSalary="+EmployeeSalary);
        System.out.println("_____________________________________________________");
    }
}
public class ConstructorOverloading {
    public static void main(String[] args){
        Employee e1 = new Employee("Vijay");
        Employee e2 = new Employee("Kiren",340000);

        e1.Output();
        e2.Output();
    }
}
