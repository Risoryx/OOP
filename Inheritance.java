class Bank{
    String bankName;                      // It is String and not string. String is a class and not a primitive data type.
    String branch;
    Bank(String bname,String bh){
        this.bankName=bname;
        this.branch=bh;
    }
    void displayBankDetails(){
        System.out.println("bank name is " +this.bankName);
        System.out.println("branch name is " +this.branch);
    }
}

class SBAccount extends Bank{
    String accountHolder;
    double balance;
    int account_no;
    SBAccount(String bname,String bh,String ah,double bal,int acno){
        super(bname,bh);                                                // Since constructor of superclass is parameterised, if we don't provide super with arguments there will be an error since the superclass has no default constructor.
        accountHolder=ah;
        balance=bal;
        account_no=acno;
    }
    void displaySBDetails(){
            System.out.println("Bank name is " +bankName);
            System.out.println("Branch is " +branch);
            System.out.println("Account holder is " +accountHolder);
            System.out.println("Balance is "+ balance);
            System.out.println("Account no: "+account_no);
    }
}


public class Inheritance{
    public static void main(String args[]){
        Bank b=new Bank("Krishnadas","Canara");                                             // You need to put the String parameters in double quotes.
        SBAccount c=new SBAccount("PNB","Palakkad","Krishnadas",22200,1920);
        b.displayBankDetails();
        c.displaySBDetails();
    }
}