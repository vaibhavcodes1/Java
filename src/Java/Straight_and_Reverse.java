package Java;
public class Straight_and_Reverse {

    static void printStraight(int n) {
        for(int i=0;i<n;i++){
            if(n==0){
                return;
            }
            System.out.print(i);
        }
    }

        static void printNumber(int n) {
            if (n == 0) {
                return;
            } else {
                System.out.print(n);
                printNumber(n-1);
            }
        }
        public static void main(String[] args){
            printStraight(5);
            printNumber(5);
        }
    }
