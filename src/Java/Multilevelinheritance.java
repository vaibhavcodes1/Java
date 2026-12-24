package Java;
class Person{
    String name;
    Person(String name){
        this.name = name;
    }
}

class Employe extends Person{
    int Employeid;
    Employe(String name ,int Employeid){
        super(name);
     this.Employeid = Employeid;
    }
}
class Managerr extends Employe{
    String department;
    Managerr(String name, int Employeid, String department){
        super(name,Employeid);
        this.department = department;
    }
}
public class Multilevelinheritance {
    public static void main(String[] args){
        Managerr m1 = new Managerr("Virax",1,"Comp");
    }


}
