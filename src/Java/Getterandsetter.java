package Java;
class Studt {
    private String name;
    private int age;

    //Setter for name
    public void setName(String name) {
        this.name = name;
    }

    //Getter for name
    public String getName() {
        return name;
    }

    //setter for age
    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Invalid Age");
        }
    }

    //Getter for age
    public int getAge() {
        return age;
    }
}
public class Getterandsetter {
    public static void main(String[] args){
        Studt s1 = new Studt();
        s1.setName("Ransom");
        s1.setAge(22);
        System.out.println(s1.getName());
        System.out.println(s1.getAge());
    }
}
