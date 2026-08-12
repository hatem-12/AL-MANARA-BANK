package Classes;

public abstract class Account {
    private final int accountNumber;
    private Customers owner;
    private double balance;
    private AccountStatues status;
    private  int transactionCount = 0;
    private final static double minTransactionAmount=50;
    private  static int accountsCount = 0;

    public Account(Customers owner, double balance, AccountStatues status) {
        this.accountNumber = ++accountsCount;
        setOwner(owner);
        setBalance(balance);
        setStatus(status);
    }

    protected void setBalance(double balance) {
            this.balance = balance;
    }

    public static double getMinTransactionAmount() {
        return minTransactionAmount;
    }

    protected void setOwner(Customers owner) {
        if(owner!=null){
            this.owner = owner;
        }
    }

    public void setStatus(AccountStatues status) {
        if(status!=null){
            this.status = status;
        }
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public Customers getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public AccountStatues getStatus() {
        return status;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public static int getAccountsCount() {
        return accountsCount;
    }

    protected void incrementTransactionCount() {
        ++transactionCount;
    }

    public abstract void displayAccountInfo();
    public boolean notAllowedTransaction(){
        if(getStatus()==AccountStatues.CLOSED ||getStatus()==AccountStatues.FROZEN){
            return true;
        }
        return false;
    }
    public void deposit(double amount) {
        if (notAllowedTransaction()){
            System.out.println(status.getTransactionMessage());
            return;
        }
        if ( amount>=minTransactionAmount) {
            double currentBalance=getBalance();
            System.out.println("Deposit operation success.");
            System.out.print("Current balance = $"+currentBalance);
            setBalance((getBalance()+amount));
            System.out.print("\t\t"+"New balance =  $" + getBalance());
            incrementTransactionCount();
            return;
        }
        System.out.println("Invalid amount.Must be positive and equal or larger than min transaction amount.");
    }

    public abstract void withdraw(double amount);

}
