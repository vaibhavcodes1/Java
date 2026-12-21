package Java;
import java.util.ArrayList;
public class ArrayDemo {
    public static void main(String[] args){
        ArrayList<String> str = new ArrayList<>();
        str.add("Name1");
        str.add("Name2");
        str.add("Name3");
        str.add("Name4");
        str.add("Name5");
        System.out.println("Array Elements");
        for(int i=0; i<str.size(); i++){
            System.out.println(str.get(i));
        }
        str.remove(2);
        System.out.println("After removing:"+str);
        str.add(1,"New Name");
        for(int i=0; i<str.size(); i++){
            System.out.println(str.get(i));
        }
    }
}
