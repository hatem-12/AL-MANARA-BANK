package Classes;

public class Customers {
    private final int customerId;
    private String fullName;
        private String nationalId;
   private String phoneNumber;
   private Tier tier;
   private  int AccountsCount=0;
    private static int customersCount =0;

    public Customers(String fullName, String nationalId,Tier tier){
        this.customerId = ++customersCount;
        setFullName(fullName);
        setNationalId(nationalId);
        setTier(tier);
        setPhoneNumber(" ");
    }

    public Customers( String fullName, String nationalId,Tier tier, String phoneNumber) {
        this(fullName, nationalId,tier);
        setPhoneNumber(phoneNumber);
    }

    public  int getCustomerAccountscount() {
        return AccountsCount;
    }

    public  void IncreaseCustomerAccountscount() {
        ++AccountsCount;
    }

    public static void setCustomersCount(int customersCount) {
        Customers.customersCount = customersCount;
    }

    public void setTier(Tier tier) {
        if(tier==null){
            System.out.println("Tier can't be empty.");
            return;
        }
        this.tier = tier;
    }
    public int getCustomerId() {
        return customerId;
    }

    public Tier getTier() {
        return tier;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
    if(fullName!=null&& !fullName.trim().isEmpty()){
        this.fullName = fullName.trim();
    }
    else{
        System.out.println("Name can't be empty");
    }
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        if(nationalId==null|| nationalId.trim().isEmpty() ){
            this.nationalId="Not found";
            return;
        }
        if (nationalId.trim().matches("\\d{10,15}")) {
            this.nationalId = nationalId.trim();
        } else {
            System.out.println("National ID must contain digits only.");
        }
    }
    public static int getCustomersCount() {
        return customersCount;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        if(phoneNumber==null|| phoneNumber.trim().isEmpty() ){
            this.phoneNumber="Not found";
            return;
        }
    if(phoneNumber.trim().matches("\\d{7,15}")){
        this.phoneNumber = phoneNumber.trim();
    }else{
        System.out.println("Phone number must contain digits only.");
    }
    }

   public void decrementCustomerAccountscount(){
        if(AccountsCount>0){
            AccountsCount--;
        }
   }
    public void displayCustomerInfo(){
        System.out.println("Customer Id: "+getCustomerId());
        System.out.println("Customer fullname: "+getFullName());
        System.out.println("Customer National id: "+getNationalId());
        System.out.println("Customer Phone number: "+getPhoneNumber());
        System.out.println("Customer Tier: "+getTier());
    }

}
