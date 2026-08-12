package Classes;

public enum AccountStatues {
     ACTIVE("Transactions are allowed."),
    FROZEN("Account has been FROZEN,Transactions are not allowed."),
    CLOSED("The account has been closed and cannot be used for normal transactions.");
     private final String transactionMessage;
AccountStatues(String transactionMessage){
    this.transactionMessage=transactionMessage;
}

    public String getTransactionMessage() {
        return transactionMessage;
    }
}
