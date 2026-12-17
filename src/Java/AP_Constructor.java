package Java;
class Mobile{
    String Brand;
    float price;
    //No Argument Constructor
    Mobile(){
        this.Brand = "Unknown";
        this.price = 0;
    }
    //Parametrized Constructor
    Mobile(String Brand, float price){
       this.Brand = Brand;
       this.price = price;
    }
    void display(){
        System.out.println("MobileName="+Brand);
        System.out.println("MobilePrice="+price);
        System.out.println("___________________________________");
    }
}
public class AP_Constructor {
    public static void main(String[] args){
        Mobile m1 = new Mobile();
        Mobile m2 = new Mobile("Samsung",32100);

        m1.display();
        m2.display();
    }
}
