package Java;
public class ReverseNumbers {
    static void printNumber(int n) {
        if (n == 0) {
            return;
        } else {
            System.out.println(n);
            printNumber(n - 1);
        }
    }
    public static void main(String[] args){
        printNumber(5);
    }
}