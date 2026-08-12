package Classes;

public class FixedDepositAccount extends Account {
    private static final double interestRate = .1;
    private final int durationInMonths;
    private static final double minBalance=10000;
    private int elapsedMonths;

    public FixedDepositAccount(Customers owner, double balance, AccountStatues status, int durationInMonths, int elapsedMonths) {
        super(owner, balance, status);
        this.durationInMonths = durationInMonths;
        setElapsedMonths(elapsedMonths);
    }

    public static double getMinBalance() {
        return minBalance;
    }

    public static double getInterestRate() {
        return interestRate;
    }

    public int getDurationInMonths() {
        return durationInMonths;
    }

    public int getElapsedMonths() {
        return elapsedMonths;
    }

    public void setElapsedMonths(int elapsedMonths) {
        if(elapsedMonths>=0){
            this.elapsedMonths = elapsedMonths;
        }
        else{
            System.out.println("elapsed Months must be positive .");
        }
    }

    public int getRemainingMonths() {
        if (durationInMonths > elapsedMonths) {
            return durationInMonths - elapsedMonths;
        }
        return 0;
    }

    public boolean isMaturity() {
        if (durationInMonths <= elapsedMonths) {
            return true;
        }
        return false;
    }

    @Override
    public void withdraw(double amount) {
        if(notAllowedTransaction()){
            return;
        }
        if (amount<= 0 || amount<getMinTransactionAmount()) {
            System.out.println("Invalid amount.Must be positive ,equal or larger than min transaction amount");

            return;
        }
        if (isMaturity()) {
            if (amount <= getBalance()) {
                double currentBalance=getBalance();
                setBalance(getBalance() - amount);
                incrementTransactionCount();
                System.out.println("Withdrawing successfully.");
                System.out.print("Current balance = $"+currentBalance);
                System.out.print("\t\t"+"New balance =  $" + getBalance());
                return;
            } else {
                System.out.println("Withdrawing Failed amount larger than balance.");
            }
        } else {
            System.out.println("Withdrawal rejected.");
            System.out.println(getRemainingMonths() + " months remaining.");
        }
    }
    public void displayAccountInfo() {
        System.out.println("Account Number:" + getAccountNumber());
        System.out.println("Account owner name: " + getOwner().getFullName());
        System.out.println("Account owner id: " + getOwner().getCustomerId());
        System.out.println("Account balance:" + getBalance());
        System.out.println("Account interest: " + calculateInterest());
        System.out.println("Account statues:" + getStatus());
        System.out.println("Account duration months: "+getDurationInMonths());
        System.out.println("Account elapsed months: "+getElapsedMonths());
        System.out.println("Account is maturity: "+isMaturity());
        System.out.println("Account Type: Fixed Deposit Account.");

    }
    public double calculateInterest(){
        return getBalance()*(interestRate+getOwner().getTier().getInterestBonus());
    }

}
