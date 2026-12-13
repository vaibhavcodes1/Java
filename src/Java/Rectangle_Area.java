package Java;
class Rectangle{
    float length;
    float breadth;

    Rectangle(float length, float breadth){
        this.length = length;
        this.breadth = breadth;
    }
    void Display(){
        System.out.println("Length="+length);
        System.out.println("Breadth="+breadth);
        System.out.println("Area of Rectangle="+(length*breadth));

    }
}
public class Rectangle_Area{
    public static void main(String[] args){
        Rectangle r1 = new Rectangle(10f,74f);
        r1.Display();
    }
}
