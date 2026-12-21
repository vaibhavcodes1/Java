package Java;
class Animal{
    void eat(){
        System.out.println("Animal is eating");
    }
    void sleep(){
        System.out.println("Animal is sleeping");
    }
    void run(){
        System.out.println("Animal is running");
    }
}

class Dog extends Animal{
    void bark(){
        System.out.println("Dog is barking");
    }
}
class Cat extends Animal{
    void meow(){
        System.out.println("Cat is meowing");
    }
}
class Cow extends Animal{
    void moo(){
        System.out.println("Cow is mooing");
    }
}
public class AnimalHierarchy {
    public static void main(String[] args){
        Dog d1 = new Dog();
        d1.eat();
        d1.sleep();
        d1.bark();
        System.out.println("--------------------------");
        Cat c1 = new Cat();
        c1.eat();
        c1.sleep();
        c1.meow();
        System.out.println("--------------------------");
        Cow c = new Cow();
        c.eat();
        c.sleep();
        c.run();
        c.moo();
    }
}
