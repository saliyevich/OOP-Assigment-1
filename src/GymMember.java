public class GymMember {

    // Fields

    private static int nextId = 1;
    private final int id;

    private String name;
    private int age;
    private boolean membershipActive;
    private double monthlyFee;
    private int visits = 0;

    private static final double STANDARD_FEE = 15000;
    private static final double VIP_FEE = 25000;

    // Constructor

    public GymMember(String name, int age, double monthlyFee){
        setName(name);
        setAge(age);
        setMonthlyFee(monthlyFee);
        membershipActive = true;
        id = nextId++;
    }

    public GymMember(String name, int age){
        this(name, age, STANDARD_FEE);
    }

    // Setter

    public void setName(String name) {
        if(name == null || name.trim().isEmpty()){
            throw new
                    IllegalArgumentException("Write your name");
        }
        else
            this.name = name.trim();
    }

    public void setAge(int age) {
        if (age < 14) {
            throw new
                    IllegalArgumentException("Age must be at least 14");
        }
        else
            this.age = age;
    }

    public void setMonthlyFee(double monthlyFee) {
        if(monthlyFee != STANDARD_FEE && monthlyFee != VIP_FEE){
            throw new
                    IllegalArgumentException("Enter the Standard fee or VIP fee");
        }
        else
            this.monthlyFee = monthlyFee;
    }


    // Getter

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public boolean isMembershipActive() {
        return membershipActive;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    public int getVisits() {
        return visits;
    }

    // Action

    public void activateMembership() {
        this.membershipActive = true;
        System.out.println("Membership is activated");
    }

    public void cancelMembership(){
        this.membershipActive = false;
        System.out.println("Membership is deactivated");
    }

    public boolean checkIn(){
        if(membershipActive){
            visits++;
            return true;
        }
        else{
            return false;
        }
    }

    @Override
    public String toString(){
        return "ID: " + id +
                "\nName: " + name +
                "\nAge: " + age +
                "\nStatus: " + membershipActive +
                "\nPrice: " + monthlyFee +
                "\nVisits: " + visits;
    }
}
