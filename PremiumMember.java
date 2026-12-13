public class PremiumMember extends Member implements Billable {
    private double monthlyFee;
    public PremiumMember(String name, int age) {
        super(name, age);
        this.monthlyFee = 2000;
    }

    @Override
    public double calculateFee() {
        return monthlyFee;
    }

    @Override
    public String getMembershipType() {
        return "Premium";
    }

    @Override
    public String describe() {
        return super.describe() + " | Access: Full Gym + Personal Training";
    }

    @Override
    public double calculateBill() {
        return calculateFee();
    }
}
