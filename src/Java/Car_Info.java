package Java;
class Car{
    String brand;
    int model;
    long price;

    Car(String brand, int model, long price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }
        void displaymethod(){
            System.out.println("Brand:"+brand);
            System.out.println("Model:"+model);
            System.out.println("Price:"+price);
            System.out.println("---------------------------------------");
        }
    }
public class Car_Info {
    public static void main(String[] args){
        Car c1 = new Car("BMW",2022,9000000);
        Car c2 = new Car("G-WAGON",2025,15000000);
        Car c3 = new Car("Audi",2026,8300000);

        c1.displaymethod();
        c2.displaymethod();
        c3.displaymethod();
    }
}
