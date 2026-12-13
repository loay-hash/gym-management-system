public class StudentMember extends Member implements Billable {
    private double monthlyFee;
    private String universityId;
    public StudentMember(String name, int age, String universityId) {
        super(name, age);
        this.monthlyFee = 700;
        setUniversityId(universityId);
    }

    public String getUniversityId() {
        return universityId;
    }

    public void setUniversityId(String universityId) {
        if (universityId == null || universityId.trim().isEmpty()) {
            System.out.println("Invalid university ID!");
        } else {
            this.universityId = universityId;
        }
    }

    @Override
    public double calculateFee() {
        return monthlyFee;
    }

    @Override
    public String getMembershipType() {
        return "Student";
    }

    @Override
    public String describe() {
        return super.describe();
    }

    public void showStudentDetails() {
        System.out.println("University ID: " + universityId);
    }

    @Override
    public double calculateBill() {
        return calculateFee();
    }
}
