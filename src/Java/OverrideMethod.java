package Java;
class Parent{
    void show(){
        System.out.println("Parent Class");
    }
}
class Child extends Parent{
    @Override
    void show(){
        System.out.println("Child Class");
    }
}
public class OverrideMethod {
    public static void main(String[] args){
        Child p1 = new Child();
        p1.show();
    }

}
