package Java;
class Animals{
    void makeSound(){
        System.out.println("Animals make sound");
    }
}
class Dogg extends Animals{
    @Override
    void makeSound(){
        System.out.println("Dog is making sound");
    }
}
class catt extends Animals{
    @Override
    void makeSound(){
        System.out.println("Cat is making sound");
    }
}
public class Animalmakesound {
    public static void main(String[] args){
        Animals a = new Animals();
        a.makeSound();
        Dogg d = new Dogg();
        d.makeSound();
        catt c = new catt();
        c.makeSound();
    }
}
