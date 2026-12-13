package Java;
import java.util.Scanner;

class checkint{
    void checknum(int num){
    if(num>0){
        System.out.println("positive");
    }
    else if(num<0){
        System.out.println("Negative");
    }
    else{
        System.out.println("Zero");
    }
}
}

public class CheckInteger {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        checkint obj = new checkint();
        obj.checknum(num);

    }
}
