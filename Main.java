import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Gym gym = new Gym();
        gym.addMember(new BasicMember("Ahmed", 22));
        gym.addMember(new BasicMember("Omar", 25));
        gym.addMember(new PremiumMember("Youssef", 24));
        gym.addMember(new PremiumMember("Karim", 28));
        gym.addMember(new StudentMember("Loay", 19, "ST1001"));
        gym.addMember(new StudentMember("Ziad", 20, "ST1002"));
        int choice;
        do {
            System.out.println("\n===== GYM MANAGEMENT SYSTEM =====");
            System.out.println("1. Add New Member");
            System.out.println("2. Show All Members");
            System.out.println("3. Search Member");
            System.out.println("4. Show Financial Report");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            if (input.hasNextInt()) {
                choice = input.nextInt();                
                input.nextLine();
            } else {
                System.out.println("Invalid input, please enter a number");
                input.nextLine();
                choice = 0;
                continue;
            }
            switch (choice) {
                case 1:                                    
                    System.out.println("\n===== ADD NEW MEMBER =====");
                    System.out.println("1. Basic Member");
                    System.out.println("2. Premium Member");
                    System.out.println("3. Student Member");
                    System.out.print("Choose membership type: ");
                    int type;
                    if (input.hasNextInt()) {
                        type = input.nextInt();
                        input.nextLine();
                        } else {
                            System.out.println("Invalid membership type! Please enter a number.");
                            input.nextLine();
                            break;
                            }
                            if (type < 1 || type > 3) {
                                System.out.println("Invalid membership type!");
                                break;
                                }
                                System.out.print("Enter member name: ");
                                String name = input.nextLine();
                                if (name.trim().isEmpty() || name.matches(".*\\d.*")) {
                                    System.out.println("Invalid name, please enter a valid name without numbers");
                                    break;
                                }                            
                                System.out.print("Enter member age: ");
                                int age;
                                if (input.hasNextInt()) {
                                    age = input.nextInt();
                                    input.nextLine();
                                    } else {
                                        System.out.println("Invalid age! Please enter a number.");
                                        input.nextLine();
                                        break;
                                        }

        if (type == 1) {                        
            gym.addMember(new BasicMember(name, age));
            } else if (type == 2) {
                gym.addMember(new PremiumMember(name, age));
                        } else if (type == 3) {                            
                            System.out.print("Enter university ID: ");
                            String universityId = input.nextLine();
                        gym.addMember(new StudentMember(name, age, universityId));
                        } else {
                            System.out.println("Invalid membership type");
                        }
                        break;
                case 2:
                     gym.showAllMembers();
                     break;
                case 3:
                    System.out.println("\n===== SEARCH MEMBER =====");
                    System.out.println("1. Search by ID");
                    System.out.println("2. Search by Name");
                    System.out.print("Choose search method: ");
                    int searchChoice = input.nextInt();
                    input.nextLine();
                    if (searchChoice == 1) {
                        System.out.print("Enter Member ID: ");
                        int id = input.nextInt();
                        input.nextLine();
                        gym.searchMember(id);                        
                        } else if (searchChoice == 2) {                           
                            System.out.print("Enter Member Name: ");
                            String searchName = input.nextLine();
                            gym.searchMember(searchName);
                        } else {
                            System.out.println("Invalid search option");
                        }
                        break;
                case 4:
                    gym.showFinancialReport();
                    break;
                case 5:
                    System.out.println("Thank you for using the Gym Management System");
                    break;
                    default:
                        System.out.println("Invalid choice");
            }
            } while (choice != 5);
    }
}
