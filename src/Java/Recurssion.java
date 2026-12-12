package Java;

class Recurssion{
    static void printfun(int test){
        if(test<1)
            return;
        else{
            System.out.printf("%d", test);
            printfun(test-1);
            System.out.printf("%d", test);
            return;
        }
    }
    public static void  main(String[] args){
        int test = 3;
        printfun( test);
    }
}
