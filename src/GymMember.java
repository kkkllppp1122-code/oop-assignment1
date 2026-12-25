public class GymMember {

    private static int nextId= 1;

    private final int id;
    private String name;
    private int age;
    private String membershipType;
    private double monthlyFee;
    private boolean active;

    public GymMember(String name, int age, String membershipType , double monthlyFee){
        this.id = nextId++;

        setName(name);
        setAge(age);
        setMembershipType(membershipType);
        setMonthlyFee(monthlyFee);
        this.active = true;
    }
    public GymMember(String movieTitle, int age, String membershipType) {
        this(movieTitle, age, membershipType, 7000);
    }

    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public String getMembershipType(){
        return membershipType;
    }
    public double getMonthlyFee(){
        return monthlyFee;
    }
    public boolean isActive(){

        return active;
    }

    public void setName(String name){
        if(name == null|| name.trim().isEmpty()){
            throw new IllegalArgumentException("name cant be empty. ");
        }
        this.name= name;
    }

    public void setAge(int age){
        if (age < 16 || age > 100 ){
            throw new IllegalArgumentException("age must be between 16 and 100.");
        }
        this.age = age;
    }

    public void setMembershipType(String membershipType){
        if (membershipType == null || !(membershipType.equals("Basic") || membershipType.equals("Standard") || membershipType.equals("Premium"))){
            throw new IllegalArgumentException("invalid membership type .");
        }
        this.membershipType = membershipType;
    }
    public void setMonthlyFee(double monthlyFee){
        if (monthlyFee <= 0 ){
            throw new IllegalArgumentException("monthly fee must be positive.");
        }
        this.monthlyFee= monthlyFee;
    }
    public boolean activeMember(){
        if (active ){
            return false;
        }
        active = true;
        return true;
    }
    public boolean cancelActive(){
        if (!active){
            return false;
        }
        active = false;
        return true;
    }

    public void  applyDiscount(double percentage) {
        if( percentage < 0 || percentage >100){
            throw new IllegalArgumentException("invalid discount percentage.");
        }
        monthlyFee = monthlyFee - (monthlyFee* percentage/100);
    }
    @Override
    public String toString() {
        return "GymMember{" + "id=" + id + ",name=" + name + ", age=" + age + ", membershipType= " + membershipType + ", monthlyFee =" + monthlyFee + ", active =" + active + "}";
    }
}

