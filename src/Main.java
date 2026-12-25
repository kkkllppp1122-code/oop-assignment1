public class Main {
    public static void main(String[] args){
        Gym gym = new Gym(5);

        GymMember member1= new GymMember("Alex",18,"Basic",5000);
        GymMember member2 = new GymMember("Sasha", 25, "Standard", 6000);
        GymMember member3 = new GymMember("John",63,"Standard" );
        GymMember member4 = new GymMember("Sarah" , 22, "Premium",7000);

        System.out.println("member information");
        System.out.println("id: " + member1.getId());
        System.out.println("name: "+ member1.getName());
        System.out.println("age: " + member1.getAge());
        System.out.println("membership type: " + member1.getMembershipType());
        System.out.println("monthly fee: " + member1.getMonthlyFee());
        System.out.println("active: "+ member1.isActive());

        System.out.println("\nupdating member information");
        member1.setName("Alex");
        member1.setAge(19);
        member1.setMembershipType("Premium");
        member1.setMonthlyFee(7000);
        System.out.println(member1);

        System.out.println("\nadding members");
        System.out.println("member 1 added: " + gym.addMember(member1));
        System.out.println("member 2 added: " + gym.addMember(member2));
        System.out.println("member 3 added: " + gym.addMember(member3));
        System.out.println("member 4 added: " + gym.addMember(member4));

        System.out.println("\nall members: ");
        gym.printAll();

        System.out.println("\ncancel membership");
        System.out.println("cancel membership : " + member1.cancelActive());
        System.out.println("cancel membership again : " + member1.cancelActive());

        System.out.println("\nactivate membership");
        System.out.println("active member 1 : "+ member1.activeMember());

        System.out.println("\ndiscount");
        member2.applyDiscount(30);
        System.out.println("new price after discount: " + member2.getMonthlyFee());

        System.out.println("\nsearch");
        GymMember found= gym.findById(member2.getId());
        System.out.println("found member: " + found);

        System.out.println("\nstatistic");
        System.out.println("average price: " + gym.averageMonthlyFee());

        System.out.println("aviable members: " + gym.countActiveMembers());

        System.out.println("\nremove:");
        System.out.println("member removed: "+ gym.removeById(member3.getId()));
        System.out.println("members after removal: ");
        gym.printAll();

        System.out.println("\ninvalidattion");
        try{
            GymMember invalidTicket= new GymMember("invalid",22 , "Standard", -3000);
        } catch (IllegalArgumentException e){
            System.out.println("regected: " + e.getMessage());
        }

        System.out.println("\nfull member");
        gym.addMember(new GymMember("Kevin", 17, "Standard",6000));
        gym.printAll();

        System.out.println("adding another member: " + gym.addMember(new GymMember("Felix",45,"Basic",5000)));

    }
}


