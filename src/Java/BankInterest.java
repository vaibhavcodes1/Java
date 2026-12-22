package Java;
class RBIBank{
    double getInterestRate(){
        return 0.0;
    }
}
class SBI extends RBIBank{
    @Override
    double getInterestRate(){
        System.out.println(super.getInterestRate()+"%");
        return 6.5;

    }
}
class HDFC extends RBIBank{
    @Override
    double getInterestRate(){
        return 7.0;
    }
}
class ICICI extends RBIBank{
    @Override
    double getInterestRate(){
        return 7.5;
    }
}
public class BankInterest {
    public void main(String[] args){
    RBIBank b1 = new SBI();
    RBIBank b2 = new HDFC();
    RBIBank b3 = new ICICI();
    System.out.println(b1.getInterestRate()+"%");
    System.out.println(b2.getInterestRate()+"%");
    System.out.println(b3.getInterestRate()+"%");

    }
}
