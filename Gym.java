public class Gym {
    private Member[] members = new Member[50];
    private int memberCount = 0;
    public void addMember(Member member) {
        if (memberCount < members.length) {
            members[memberCount] = member;
            memberCount++;
            System.out.println("Member added successfully!");
        } else {
            System.out.println("Gym is full!");
        }
    }
    public void showAllMembers() {
        if (memberCount == 0) {
            System.out.println("No members registered yet!");
            return;
        }

        for (int i = 0; i < memberCount; i++) {
            System.out.println(members[i].describe());
            if (members[i] instanceof StudentMember) {
                StudentMember student = (StudentMember) members[i];
                student.showStudentDetails();
            }
            System.out.println("-----------------------------");
        }
    }

    public void searchMember(int id) {
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getId() == id) {
                System.out.println("Member found!");
                System.out.println(members[i].describe());
                return;
            }
        }
        System.out.println("Member not found!");
    }

    public void searchMember(String name) {
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getName().equalsIgnoreCase(name)) {
                System.out.println("Member found!");
                System.out.println(members[i].describe());
                return;
            }
        }
        System.out.println("Member not found!");
    }

    public void showFinancialReport() {
        if (memberCount == 0) {
            System.out.println("No financial data available!");
            return;
        }
        Billable[] bills = new Billable[memberCount];
        for (int i = 0; i < memberCount; i++) {
            bills[i] = (Billable) members[i];
        }
        double totalRevenue = 0;
        for (int i = 0; i < bills.length; i++) {
            totalRevenue += bills[i].calculateBill();
        }
        double averageFee = totalRevenue / memberCount;
        System.out.println("===== GYM FINANCIAL REPORT =====");
        System.out.println("Total Monthly Revenue: " + totalRevenue + " EGP");
        System.out.println("Average Membership Fee: " + averageFee + " EGP");
        System.out.println("================================");
    }
}
