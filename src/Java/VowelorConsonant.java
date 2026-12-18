package Java;
import java.util.Scanner;
public class VowelorConsonant {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Alphabet:");
        char ch = sc.next().charAt(0);

        switch(ch){
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println("Vowel");
                break;
            default:System.out.println("Consonant");
        }
        sc.close();
    }

}

