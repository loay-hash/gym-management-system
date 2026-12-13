public class BasicMember extends Member implements Billable {
    private double monthlyFee;
    public BasicMember(String name, int age) {
        super(name, age);
        this.monthlyFee = 1000;
    }

    @Override
    public double calculateFee() {
        return monthlyFee;
    }

    @Override
    public String getMembershipType() {
        return "Basic";
    }

    @Override
    public String describe() {
        return super.describe() + " | Access: Gym Equipment";
    }

    @Override
    public double calculateBill() {
        return calculateFee();
}
}
