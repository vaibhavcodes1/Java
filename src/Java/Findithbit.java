package Java;

public class Findithbit {
    public static void main(String[] args){
        int num =10;
        int i =10;
        if((num&(1<<i))!=0)  {
            System.out.println("ith bit is 1");
        }
        else{
            System.out.println("ith bit is 0");
        }
    }
}
