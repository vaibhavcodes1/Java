package Java;

public class Number1toN {
    public static void main(String[] args) {
        Number(0);

    }

    static void Number(int n) {
        if (n == 5) {
            return;
        } else {
            System.out.println(n);
            Number(n+1);
        }
    }
}
