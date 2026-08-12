import Classes.*;

import javax.management.MBeanRegistrationException;
import java.util.Scanner;

public class Main {
    public static void registerNewCustomer(Customers[] customers, int[] customerIndex, Scanner sc) {
        if (customerIndex[0] >= 100) {
            System.out.println("Customer has max size");
            return;
        }
        System.out.println("Please enter Name,national ID,phone(optional- enter space),tier(0-STANDARD,1-SILVER,2-GOLD).");
        sc.nextLine();
        String name = sc.nextLine().trim();
        String nationalId = sc.nextLine();
        String phone = sc.nextLine().trim();
        Tier tier;
        int tierNum;

        try {
            tierNum = sc.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid tier. Please enter 0, 1, or 2.");
            sc.nextLine();
            return;
        }

        if (name.trim().isEmpty()) {
            System.out.println("Sorry invalid name.Customer not added");
            return;
        }
        if (!nationalId.trim().matches("\\d{10,15}")) {
            System.out.println("National ID must contain digits only.Customer not added.");
            return;
        }
        if (phone.trim().isEmpty()) {
            phone = "";
        } else if (!phone.trim().matches("\\d{7,15}")) {
            System.out.println("Phone number must contain digits only.Customer not added.");
            return;
        }
        switch (tierNum) {
            case 0:
                tier = Tier.STANDARD;
                break;
            case 1:
                tier = Tier.SILVER;
                break;
            case 2:
                tier = Tier.GOLD;
                break;
            default:
                System.out.println("Invalid tier,Customer not added.");
                return;
        }
        for (Customers customer : customers) {
            if (customer != null) {
                if (nationalId.equals(customer.getNationalId())) {
                    System.out.println("Sorry national Id is already exist.Customer not added");
                    return;
                }
            } else {
                break;
            }
        }
        customers[customerIndex[0]++] = new Customers(name, nationalId, tier, phone);
        System.out.println("Customer added successfully.");
    }

    public static boolean checkBalance(double balance, double minBalance) {
        if (Double.isNaN(balance) || Double.isInfinite(balance)) {
            System.out.println("Invalid balance.");
            System.out.println("Open Account failed.");
            return false;
        }
        if (balance <= 0) {
            System.out.println("Balance must be positive value.");
            System.out.println("Open Account failed.");

            return false;
        }
        if (balance < minBalance) {
            System.out.println("Balance must be equal or larger than " +minBalance);
            System.out.println("Open Account failed.");
            return false;
        }
        return true;
    }

    public static void addSavingAccount(Account[] accounts, int[] accountIndex, Scanner sc, Customers customer) {
        System.out.println("Enter Balance,Account statues(1-ACTIVE , 2-FROZEN 3-CLOSED:");
        double balance;

        try {
            balance = sc.nextDouble();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid balance.");
            sc.nextLine();
            return;
        }

        int accountStatuesNum;

        try {
            accountStatuesNum = sc.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid account status.");
            sc.nextLine();
            return;
        }
        AccountStatues accountStatues;
        if (!checkBalance(balance, SavingAccount.getMinBalance())) {
            return;
        }
        switch (accountStatuesNum) {
            case 1:
                accountStatues = AccountStatues.ACTIVE;
                break;
            case 2:
                accountStatues = AccountStatues.FROZEN;
                break;
            case 3:
                accountStatues = AccountStatues.CLOSED;
                break;
            default:
                System.out.println("account statues must be 1-ACTIVE , 2-FROZEN 3-CLOSED. ");
                System.out.println("Open Account failed.");
                return;
        }

        accounts[accountIndex[0]++] = new SavingAccount(customer, balance, accountStatues);
        customer.IncreaseCustomerAccountscount();
        System.out.println("Saving Account added successfully");

    }

    public static void addFixedAccount(Account[] accounts, int[] accountIndex, Scanner sc, Customers customer) {
        System.out.println("Enter Balance,Account statues(1-ACTIVE , 2-FROZEN , 3-CLOSED) , durationInMonths,elapsedMonths: ");
        double balance;
        try {
            balance = sc.nextDouble();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid balance.");
            sc.nextLine();
            return;
        }

        int accountStatuesNum;
        try {
            accountStatuesNum = sc.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid account status.");
            sc.nextLine();
            return;
        }

        int durationInMonths;
        try {
            durationInMonths = sc.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid duration.");
            sc.nextLine();
            return;
        }

        int elapsedMonths;
        try {
            elapsedMonths = sc.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid elapsed months.");
            sc.nextLine();
            return;
        }
        if (Double.isNaN(balance) || Double.isInfinite(balance)) {
            System.out.println("Invalid balance.");
            System.out.println("Open Account failed.");
            return;
        }

        AccountStatues accountStatues;
        if (!checkBalance(balance,FixedDepositAccount.getMinBalance())) {
            return;
        }
        if (durationInMonths <= 0) {
            System.out.println("Duration in months must be positive.");
            System.out.println("Open Account failed.");
            return;
        }
        if (elapsedMonths < 0 || elapsedMonths > durationInMonths) {
            System.out.println("Elapsed months must be between 0 and duration.");
            System.out.println("Open Account failed.");
            return;
        }

        switch (accountStatuesNum) {
            case 1:
                accountStatues = AccountStatues.ACTIVE;
                break;
            case 2:
                accountStatues = AccountStatues.FROZEN;
                break;
            case 3:
                accountStatues = AccountStatues.CLOSED;
                break;
            default:
                System.out.println("account statues must be 1-ACTIVE , 2-FROZEN 3-CLOSED. ");
                System.out.println("Open Account failed.");
                return;
        }


        accounts[accountIndex[0]++] = new FixedDepositAccount(customer, balance, accountStatues, durationInMonths, elapsedMonths);
        customer.IncreaseCustomerAccountscount();
        System.out.println("Fixed Deposit Account added successfully");

    }

    public static void addCurrentAccount(Account[] accounts, int[] accountIndex, Scanner sc, Customers customer) {
        System.out.println("Enter Balance,Account statues(1-ACTIVE , 2-FROZEN , 3-CLOSED) and overdrafting:");
        double balance;

        try {
            balance = sc.nextDouble();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid balance.");
            sc.nextLine();
            return;
        }

        int accountStatuesNum;

        try {
            accountStatuesNum = sc.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid account status.");
            sc.nextLine();
            return;
        }

        double overdraft;

        try {
            overdraft = sc.nextDouble();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid overdraft limit.");
            sc.nextLine();
            return;
        }
        if (Double.isNaN(overdraft) || Double.isInfinite(overdraft) || overdraft <= 0) {
            System.out.println("Overdraft limit must be a positive valid number.");
            System.out.println("Open Account failed.");
            return;
        }
        AccountStatues accountStatues;
        if (!checkBalance(balance, CurrentAccount.getMinBalance())) {
            return;
        }
        switch (accountStatuesNum) {
            case 1:
                accountStatues = AccountStatues.ACTIVE;
                break;
            case 2:
                accountStatues = AccountStatues.FROZEN;
                break;
            case 3:
                accountStatues = AccountStatues.CLOSED;
                break;
            default:
                System.out.println("account statues must be 1-ACTIVE , 2-FROZEN 3-CLOSED. ");
                System.out.println("Open Account failed.");
                return;
        }


        accounts[accountIndex[0]++] = new CurrentAccount(customer, balance, accountStatues, overdraft);
        customer.IncreaseCustomerAccountscount();
        System.out.println("Current Account added successfully");

    }

    public static void openNewAccount(Account[] accounts, Customers[] customers, int[] accountIndex, Scanner sc) {
        System.out.println("Please enter customer id:");
        int customerId;

        try {
            customerId = sc.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid customer ID.");
            sc.nextLine();
            return;
        }
        boolean customerFound = false;
        Customers validCustomer = null;
        for (Customers customer : customers) {
            if(customer!=null){
            if (customerId == customer.getCustomerId()) {
                customerFound = true;
                validCustomer = customer;
                break;
            }
            }

        }
        if (!customerFound) {
            System.out.println("Customer id not Found.");
            System.out.println("Open Account failed.");

            return;
        }
        if (validCustomer.getCustomerAccountscount() >= 5) {
            System.out.println("Customer reached the maximum number of accounts.");
            System.out.println("Open Account failed.");
            return;
        }
        if (accountIndex[0] >= 200) {
            System.out.println("accounts has max size");
            System.out.println("Open Account failed.");
            return;
        }
        System.out.println("Account types:\n" +
                "1)Saving Account.\n" +
                "2)Current Account.\n" +
                "3)Fixed Deposit Account.\n" +
                "Choose Account."
        );
        int accountType;

        try {
            accountType = sc.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid account type.");
            sc.nextLine();
            return;
        }
        switch (accountType) {
            case 1:
                addSavingAccount(accounts, accountIndex, sc, validCustomer);
                break;
            case 2:
                addCurrentAccount(accounts, accountIndex, sc, validCustomer);
                break;
            case 3:
                addFixedAccount(accounts, accountIndex, sc, validCustomer);
                break;
            default:
                System.out.println("Invalid type.");
                System.out.println("Open Account failed.");
                return;
        }

    }

    public static void depositMoney(Account[] accounts, Scanner sc) {
        if(accounts[0]==null){
            System.out.println("No Account exist.");
            return;
        }
        System.out.println("Please enter account number and a deposit amount.");
        int accountNumber;
        try {
            accountNumber = sc.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid account number.");
            sc.nextLine();
            return;
        }
        double amount;
        try {
            amount = sc.nextDouble();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid amount.");
            sc.nextLine();
            return;
        }

        if (Double.isNaN(amount) || Double.isInfinite(amount) ||
                amount < Account.getMinTransactionAmount()) {
            System.out.println("Amount must be at least $" +
                    Account.getMinTransactionAmount());
            return;
        }
        for (Account account : accounts) {
            if (account != null) {
                if (account.getAccountNumber() == accountNumber) {
                    if (account.notAllowedTransaction()) {
                        System.out.println(account.getStatus().getTransactionMessage());
                        return;
                    }
                    account.deposit(amount);
                    return;
                }
            }
        }
        System.out.println("Sorry account not found.");
    }

    public static void withdraw(Account[] accounts, Scanner sc) {
        if(accounts[0]==null){
            System.out.println("No Account exist.");
            return;
        }
        System.out.println("Please enter account number and withdrawal amount.");
        int accountNumber;
        try {
            accountNumber = sc.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid account number.");
            sc.nextLine();
            return;
        }

        double amount;
        try {
            amount = sc.nextDouble();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid amount.");
            sc.nextLine();
            return;
        }

        if (Double.isNaN(amount) || Double.isInfinite(amount) ||
                amount < Account.getMinTransactionAmount()) {
            System.out.println("Amount must be at least $" +
                    Account.getMinTransactionAmount());
            return;
        }

        for (Account account : accounts) {
            if (account != null) {
                if (account.getAccountNumber() == accountNumber) {
                    if (account.notAllowedTransaction()) {
                        System.out.println(account.getStatus().getTransactionMessage());
                        return;
                    }
                    account.withdraw(amount);
                    return;
                }
            }
        }
        System.out.println("Sorry account not found.");

    }

    public static void transferBetweenAccounts(Account[] accounts, Scanner sc) {
        if (accounts[0] == null) {
            System.out.println("No Account exist.");
            return;
        }

        System.out.println("Enter source account number, destination account number, and amount.");

        int sourceAccountNumber;
        try {
            sourceAccountNumber = sc.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid source account number.");
            sc.nextLine();
            return;
        }

        int destinationAccountNumber;
        try {
            destinationAccountNumber = sc.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid destination account number.");
            sc.nextLine();
            return;
        }

        double amount;
        try {
            amount = sc.nextDouble();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid amount.");
            sc.nextLine();
            return;
        }

        if (sourceAccountNumber == destinationAccountNumber) {
            System.out.println("Source and destination accounts cannot be the same.");
            return;
        }

        if (Double.isNaN(amount) || Double.isInfinite(amount)
                || amount < Account.getMinTransactionAmount()) {
            System.out.println("Amount must be at least $"
                    + Account.getMinTransactionAmount());
            return;
        }

        Account sourceAccount = null;
        Account destinationAccount = null;

        for (Account account : accounts) {
            if (account != null) {

                if (account.getAccountNumber() == sourceAccountNumber) {
                    sourceAccount = account;
                }

                if (account.getAccountNumber() == destinationAccountNumber) {
                    destinationAccount = account;
                }
            }
        }

        if (sourceAccount == null) {
            System.out.println("Sorry source account not found.");
            return;
        }

        if (destinationAccount == null) {
            System.out.println("Sorry destination account not found.");
            return;
        }

        if (sourceAccount.notAllowedTransaction()) {
            System.out.println(sourceAccount.getStatus().getTransactionMessage());
            System.out.println("Transfer failed.");
            return;
        }

        if (destinationAccount.notAllowedTransaction()) {
            System.out.println(destinationAccount.getStatus().getTransactionMessage());
            System.out.println("Transfer failed.");
            return;
        }

        double oldSourceBalance = sourceAccount.getBalance();
        double oldDestinationBalance = destinationAccount.getBalance();

        sourceAccount.withdraw(amount);

        if (sourceAccount.getBalance() == oldSourceBalance) {
            System.out.println("Transfer failed. Could not withdraw from source account.");
            return;
        }

        destinationAccount.deposit(amount);

        if (destinationAccount.getBalance() == oldDestinationBalance + amount) {
            System.out.println("Successfully Transfer.");
        } else {
            sourceAccount.deposit(amount);
            System.out.println("Transfer failed. Transaction was rolled back.");
        }
    }
    public static void displayCustomerAccounts(Scanner sc, Account[] accounts, Customers[] customers) {
        if (customers[0] == null) {
            System.out.println("No customers to display it.");
            return;
        }
        System.out.println("Please enter customer ID :");
        int customerId;
        try {
            customerId = sc.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid customer ID.");
            sc.nextLine();
            return;
        }
        boolean custfound = false;
        if (customerId <= 0) {
            System.out.println("No id negative.");
            return;
        }
        Customers customerAccount = null;
        for (Customers customer : customers) {
            if (customer != null) {
                if (customer.getCustomerId() == customerId) {
                    customer.displayCustomerInfo();
                    customerAccount = customer;
                    custfound = true;
                    break;
                }
            }
        }
        if (!custfound) {
            System.out.println("Customer Account not found.");
            return;
        }
        if (customerAccount.getCustomerAccountscount() == 0) {
            System.out.println("this customer not have any account");
            return;
        }
        System.out.println("Customer accounts: ");
        for (Account account : accounts) {
            if (account != null) {
                if (account.getOwner().getCustomerId() == customerId) {
                    account.displayAccountInfo();
                }
            }
        }

    }

    public static void displayAllBranchAccounts(Account[] accounts) {
        if (accounts[0] == null) {
            System.out.println("No accounts to display it.");
            return;
        }
        for (Account account : accounts) {
            if (account != null) {
                account.displayAccountInfo();
            } else {
                break;
            }
        }
    }

    public static void searchAccountByNumber(Scanner sc, Account[] accounts) {
        if (accounts[0] == null) {
            System.out.println("No accounts to search it.");
            return;
        }
        System.out.println("Please enter account ID :");
        int accountNumber;
        try {
            accountNumber = sc.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid account number.");
            sc.nextLine();
            return;
        }
        if (accountNumber <= 0) {
            System.out.println("Account id must be positive numbers only.");
            return;
        }
        for (Account account : accounts) {
            if (account != null) {
                if (account.getAccountNumber() == accountNumber) {
                    account.displayAccountInfo();
                    return;
                }
            }
        }
        System.out.println("Account with your id not found.");
    }

    public static void searchAccountsByType(Scanner sc, Account[] accounts) {
        if (accounts[0] == null) {
            System.out.println("No accounts to search it.");
            return;
        }
        System.out.println("Please choose account type( 1-Saving account - 2-Current account 3-Fixed Account ):");
        int type;
        try {
            type = sc.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid account type.");
            sc.nextLine();
            return;
        }

        if (type < 1 || type > 3) {
            System.out.println("Invalid account type. Choose 1, 2, or 3.");
            return;
        }
        double combinedBalance = 0;
        int numOfMatchesAccounts = 0;
        switch (type) {
            case 1:
                for (Account account : accounts) {
                    if (account != null) {
                        if (account instanceof SavingAccount) {
                            account.displayAccountInfo();
                            combinedBalance += account.getBalance();
                            numOfMatchesAccounts++;
                        }
                    }
                }
                System.out.println("Combined Balance: " + combinedBalance);
                System.out.println("Num of Matches accounts: " + numOfMatchesAccounts);
                break;
            case 2:
                for (Account account : accounts) {
                    if (account != null) {
                        if (account instanceof CurrentAccount) {
                            account.displayAccountInfo();
                            combinedBalance += account.getBalance();
                            numOfMatchesAccounts++;
                        }
                    }
                }
                System.out.println("Combined Balance: " + combinedBalance);
                System.out.println("Num of Matches accounts: " + numOfMatchesAccounts);
                break;
            case 3:
                for (Account account : accounts) {
                    if (account != null) {
                        if (account instanceof FixedDepositAccount) {
                            account.displayAccountInfo();
                            combinedBalance += account.getBalance();
                            numOfMatchesAccounts++;
                        }
                    }
                }
                System.out.println("Combined Balance: " + combinedBalance);
                System.out.println("Num of Matches accounts: " + numOfMatchesAccounts);
                break;
            default:
                System.out.println("Invalid choice type.");
                break;
        }
    }

    public static void closeAnAccount(Scanner sc, Account[] accounts) {
        if (accounts[0] == null) {
            System.out.println("No accounts to search it.");
            return;
        }
        System.out.println("Please enter account ID(numbers only) :");
        int accountNumber;
        try {
            accountNumber = sc.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid account number.");
            sc.nextLine();
            return;
        }
        if (accountNumber <= 0) {
            System.out.println("Account id must be positive numbers only.");
            return;
        }
        for (Account account : accounts) {
            if (account != null) {
                if (account.getAccountNumber() == accountNumber) {
                    if (account.getStatus() == AccountStatues.CLOSED) {
                        System.out.println("The account is already closed.");
                        return;
                    }
                    if (account.getBalance() != 0) {
                        System.out.println("Sorry to close account balance must be zero. ");
                        return;
                    }
                    if (account instanceof FixedDepositAccount) {
                        if (!((FixedDepositAccount) account).isMaturity()) {
                            System.out.println("Fixed Deposit is not still locked before maturity.can't close account.");
                            return;
                        }
                    }

                    account.setStatus(AccountStatues.CLOSED);
                    System.out.println("Account closed successfully.");
                    account.getOwner().decrementCustomerAccountscount();
                    return;
                }
            }
        }
        System.out.println("Account not found.");
    }

    public static void printMenu() {
        System.out.println("\t\tBank Menu\n"
                + "===================================\n"
                + "1) Register New Customer\n" +
                "2) Open New Account\n" +
                "3) Deposit Money\n" +
                "4) Withdraw Money\n" +
                "5) Transfer Between Accounts\n" +
                "6) Display Customer Accounts\n" +
                "7) Display All Branch Accounts\n" +
                "8) Search Account by Number\n" +
                "9) Search Accounts by Type\n" +
                "10) Close an Account\n" +
                "0) Exit" +
                "===================================\n" +
                "Choose the operation: "
        );
    }

    public static void Al_ManaraBankSystem() {
        Scanner sc = new Scanner(System.in);
        Customers[] customers = new Customers[100];
        Account[] accounts = new Account[200];
        int[] customerIndex = {0};
        int[] accountIndex = {0};
        boolean flag=true;
        do{
            printMenu();
            int choice;

            try {
                choice = sc.nextInt();
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid menu choice.");
                sc.nextLine();
                continue;
            }
            switch (choice){
                case 0:
                    System.out.println("Thank you for use AL Manara Bank.");
                    flag=false;
                    break;
                case 1:
                    registerNewCustomer(customers,customerIndex,sc);
                    break;
                case 2:
                    openNewAccount(accounts,customers,accountIndex,sc);
                    break;
                case 3:
                    depositMoney(accounts,sc);
                    break;
                case 4:
                    withdraw(accounts,sc);
                    break;
                case 5:
                    transferBetweenAccounts(accounts,sc);
                    break;
                case 6:
                    displayCustomerAccounts(sc,accounts,customers);
                    break;
                case 7:
                    displayAllBranchAccounts(accounts);
                    break;
                case 8:
                    searchAccountByNumber(sc,accounts);
                    break;
                case 9:
                    searchAccountsByType(sc,accounts);
                    break;
                case 10:
                    closeAnAccount(sc,accounts);
                    break;
                default:
                    System.out.println("Invalid choice. Please choose from 0 to 10.");            }
        }while (flag);
    }

    public static void main(String[] args) {
        Al_ManaraBankSystem();
    }
}