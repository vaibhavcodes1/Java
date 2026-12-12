package Java;

public class BinarytoDecimal {
    public static void main(String[] args){
        int binary = 1101;
        int decimal = 0;
        int power = 1;
        while(binary>0){
            int rem = binary%10;
            decimal = decimal+rem*power;
            power = power*2;
            binary = binary/10;
        }
        System.out.println(decimal);
    }
}
