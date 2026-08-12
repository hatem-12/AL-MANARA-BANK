package Classes;

public class CurrentAccount extends Account {
    private final double overdraftLimit;
    private static final double minBalance=5000;

    public CurrentAccount(Customers owner, double balance, AccountStatues status, double overdraftLimit) {
        super(owner, balance, status);
        if(overdraftLimit>0){
            this.overdraftLimit = overdraftLimit;
        }else{
          this.overdraftLimit=1000;
        }
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void withdraw(double amount) {
      if(notAllowedTransaction()){
            return;
        }
        if (amount <= 0 || amount<getMinTransactionAmount()) {
            System.out.println("Invalid amount.Must be positive ,equal or larger than min transaction amount");
            return;
        }
        double newBalance=getBalance()-amount;
        if (newBalance>= -getOverdraftLimit()) {
            double currentBalance=getBalance();
            setBalance(getBalance() - amount);
            incrementTransactionCount();
            System.out.println("Withdrawing successfully.");
            System.out.print("Current balance = $"+currentBalance);
            System.out.print("\t\t"+"New balance =  $" + getBalance());
        } else {
            System.out.println("Withdrawing Failed larger than overdraft Limit.");
        }
    }

    public static double getMinBalance() {
        return minBalance;
    }

    public void displayAccountInfo() {
        System.out.println("Account Number:" + getAccountNumber());
        System.out.println("Account owner name: " + getOwner().getFullName());
        System.out.println("Account owner id: " + getOwner().getCustomerId());
        System.out.println("Account balance:" + getBalance());
        System.out.println("Account statues:" + getStatus());
        System.out.println("Account Type: Current Account.");
        System.out.println("Account Overdraft Limit(:" + getOverdraftLimit());
        System.out.println("Account Using Overdraft :" + isUsingOverdraft());

    }

    public boolean isUsingOverdraft() {
        if (getBalance() < 0) {
            return true;
        }
        return false;
    }
}
