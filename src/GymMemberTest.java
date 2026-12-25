public class GymMemberTest {
    public static void main(String[] args) {
        GymMember member = new GymMember("Alex", 20, "Premium", 7000);

        //normal
        check("correct name.", member.getName().equals("Alex"));
        check("correct monthly fee.", member.getMonthlyFee() == 7000);
        check("membership is active.", member.isActive());

        check("cancellation works.", member.cancelActive());
        check("already cancelled membership cant cancel again.", !member.cancelActive());

        check("activation works. ", member.activeMember());

        member.applyDiscount(35);
        check("35 percent discount works.", member.getMonthlyFee() == 4550);

        GymMember minAge = new GymMember("Tony", 16, "Basic", 5000);
        check("minimum age 16 is accepted.", minAge.getAge() == 16);

        GymMember maxAge= new GymMember("Mike",100, "Basic", 5000);
        check("maximum age 100 is accepted",maxAge.getAge()==100);

        GymMember discountTest= new GymMember("Sam",21,"Standard" , 7000);
        discountTest.applyDiscount(0);
        check("0 persent discount works",discountTest.getMonthlyFee()==7000);
        discountTest.applyDiscount(100);
        check("100 percent discount works",discountTest.getMonthlyFee()==0);

        Gym gym = new Gym(1);
        check("first member can be added.", gym.addMember(member));
        check("full gym rejects another member.", !gym.addMember(minAge));

        check("search finds existing member.", gym.findById(member.getId()) == member);

        check("average fee is calculated correctly", gym.averageMonthlyFee() == 4550);

        check("active members counted correctly",gym.countActiveMembers() == 1);

        check("remove existig member works.", gym.removeById(member.getId()));

        check("empty gym return 0 available members.", gym.countActiveMembers() == 0);
        check("empty gym average fee return 0",gym.averageMonthlyFee()==0);

        check("search for not existing member returns null ",gym.findById(999)==null);
        check("removing not existing member returns false",!gym.removeById(999));

        try{
            member.setAge(10);
            check("invalid age through setter is rejected",false);
        }catch(IllegalArgumentException e){
            check("invalid age through setter is rejected",true);
        }

        try {
            new GymMember("Alex", 20, "High", 4000);
            check("invalid membership type is rejected .", false);
        } catch (IllegalArgumentException e) {
            check("invalid membership type is rejected .", true);
        }

        try {
            new GymMember("Alex", 25, "Premium", -8000);
            check("negative monthly fee is rejected .", false);
        } catch (IllegalArgumentException e) {
            check("negative monthly fee is rejected .", true);
        }

        try {
            new Gym(0);
            check("0 capacity is rejected .", false);
        } catch (IllegalArgumentException e) {
            check("0 capacity is rejected .", true);
        }

        try {
            member.applyDiscount(160);
            check("invalid discount is rejected .", false);
        } catch (IllegalArgumentException e) {
            check("invalid discount is rejected .", true);
        }

        try{
            member.applyDiscount(-40);
            check("negative discount is rejected.",false);
        }catch(IllegalArgumentException e) {
            check("negative discount is rejected.",true);
        }
    }
    static void check(String name, boolean good){
        System.out.println((good? "pass " : "fail ")+ name);
    }
}
