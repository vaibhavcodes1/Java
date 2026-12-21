package Java;
class Accountbank {
    String Accountholder;
    Double balance;

    Accountbank(String Accountholder, Double balance) {
        this.Accountholder = Accountholder;
        this.balance = balance;
    }

    void deposite(int amount) {
        if(amount<0) throw new IllegalArgumentException("Deposite amount cannot be negative");
        balance = balance + amount;
        System.out.println("After deposite amount=" + balance);

    }

    void display() {
        System.out.println("AccountHolder_Name:" + Accountholder);
        System.out.println("Balance" + balance);
        System.out.println("----------------------------------------------");

    }
}

    public class BankAccount {
        public static void main(String[] args) {
            Accountbank a1 = new Accountbank("Vijay", 78922.11);
            a1.display();
            Accountbank a2 = new Accountbank("Cryo", 84232.14);
            a2.display();

            a1.deposite(3000);
            a1.display();

        }
    }
