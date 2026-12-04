package Java;
class Fibonacciseries{
    public static void main(String[] args){
        int n = 101;
        long first = 0;
        long second = 1;

        for (int i=0;i<n;i++){
            if(n<=0){
                System.out.println("Enter a valid integer");
            }
            else{
                System.out.println(first+" ");
                long third = first+second;
                first = second;
                second = third;

            }
        }
    }
}
