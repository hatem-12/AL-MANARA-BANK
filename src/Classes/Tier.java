package Classes;

public enum Tier {
   STANDARD(10,0),
    SILVER(7,.05),
    GOLD(5,.1);
   private final double monthlyFee;
   private final double interestBonus;
   Tier(double monthlyFee,double interestBonus){
this.monthlyFee=monthlyFee;
this.interestBonus=interestBonus;
   }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    public double getInterestBonus() {
        return interestBonus;
    }
}
