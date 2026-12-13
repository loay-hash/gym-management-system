public abstract class Member {
    private static int nextId = 1;
    private int id;
    private String name;
    private int age;

    public Member(String name, int age) {
        this.id = nextId++;
        setName(name);
        setAge(age);
    }
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Invalid name");
        } else {
            this.name = name;
        }
    }

    public void setAge(int age) {
        if (age < 16 || age > 100) {
            System.out.println("Invalid age, age must be between 16 and 100");
        } else {
            this.age = age;
        }
    }

    public abstract double calculateFee();
    public abstract String getMembershipType();
    public String describe() {
        return "ID: " + id + " | Name: " + name + " | Age: " + age + " | Plan: " + getMembershipType() + " | Monthly Fee: " + calculateFee() + " EGP";       
    }
}