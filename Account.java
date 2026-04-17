public class Account {
    int accountNumber;
    String accountHolderName;
    double balance;


    void setAccountNumber(int accountNumber){
        this.accountNumber= accountNumber;

    }
    void setAccountHolderName(String accountHolderName){
        this.accountHolderName = accountHolderName;
    }
    void setBalance(double balance){
        this.balance = balance;
    }

    int getAccountNumber(){
        return accountNumber;
    }
    String getAccountHolderName(){
        return accountHolderName;
    }
    double getBalance(){
        return balance;
    }

    void showDetails(){
        System.out.println("Account Number="+accountNumber);
         System.out.println("Account Holder Name="+accountHolderName);
          System.out.println("Balance="+balance);
    }
    
}
