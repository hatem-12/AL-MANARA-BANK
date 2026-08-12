package Classes;

public class SavingAccount extends Account {
    private static final double annualInterestRate = .08;
    private int monthlyWithdrawalCount = 0;
    private static final double minBalance=1000;
    private static final int maxMonthlyWithdrawals = 5;
    public SavingAccount(Customers owner, double balance, AccountStatues status) {
        super(owner, balance, status);
    }

    public static double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public int getMonthlyWithdrawalCount() {
        return monthlyWithdrawalCount;
    }

    private void incrementMonthlyWithdrawalCount() {
        ++monthlyWithdrawalCount;
    }

    public static double getMinBalance() {
        return minBalance;
    }

    public static int getMaxMonthlyWithdrawals() {
        return maxMonthlyWithdrawals;
    }

    public void withdraw(double amount) {
        if(notAllowedTransaction()){
            return;
        }

        if (amount <= 0  || amount<getMinTransactionAmount()) {
            System.out.println("Invalid amount.Must be positive ,equal or larger than min transaction amount");
            return;
        }
        if (getMonthlyWithdrawalCount() >= getMaxMonthlyWithdrawals()) {
            System.out.println("You are used max monthly withdrawals .");
            return;
        }
        if (amount > 0 && amount <= getBalance() ) {
            double currentBalance=getBalance();
            setBalance((getBalance() - amount));
            incrementTransactionCount();
            incrementMonthlyWithdrawalCount();
            System.out.println("Withdrawing successfully.");
            System.out.print("Current balance = $"+currentBalance);
            System.out.print("\t\t"+"New balance =  $" + getBalance());
            return;
        } else {
            System.out.println("Invalid amount.Must be positive , smaller than balance .");
        }
    }

    @Override
    public void displayAccountInfo() {
        System.out.println("Account Number:" + getAccountNumber());
        System.out.println("Account owner name: " + getOwner().getFullName());
        System.out.println("Account balance: " + getBalance());
        System.out.println("Account interest: " + calculateInterest());
        System.out.println("Account transactions: " + getTransactionCount());
        System.out.println("Account statues:" + getStatus());
        System.out.println("Account Type: Saving Account.");
        System.out.println("Account Annual Interest Rate:" + getAnnualInterestRate());
        System.out.println("Account monthly Withdrawal Count: " + getMonthlyWithdrawalCount());

    }

    public double calculateInterest() {
         return getBalance() *
                (getAnnualInterestRate() + getOwner().getTier().getInterestBonus());
    }
}
