public class Gym {
    private final GymMember[] members;
    private int count;

    public Gym(int capacity){
        if (capacity <= 0){
            throw new IllegalArgumentException("capacity must be positive.");
        }
        members = new GymMember[capacity];
        count =0;
    }

    public boolean addMember(GymMember member){
        if (member == null){
            throw new IllegalArgumentException("member cant be null");
        }
        if (count == members.length){
            return false;
        }
        members[count]= member;
        count ++;
        return true;
    }

    public GymMember findById(int id){
        for(int i= 0 ; i < count ; i++){
            if(members[i].getId() == id){
                return members[i];
            }
        }
        return null;
    }

    public double averageMonthlyFee(){
        if (count == 0){
            return 0;
        }
        double sum = 0;
        for (int i=0 ; i < count ;i++){
            sum += members[i].getMonthlyFee();
        }
        return sum/count;
    }

    public int countActiveMembers(){
        int activeCount = 0;
        for (int i= 0 ; i < count ; i ++){
            if (members[i].isActive()){
                activeCount ++;
            }
        }
        return activeCount;
    }

    public boolean removeById(int id){
        for (int i =0 ; i< count ; i++){
            if(members[i].getId() == id){
                for(int j=i ; j< count -1 ; j++){
                    members[j] = members[j+1];
                }
                members[count - 1]= null;
                count--;
                return true;
            }
        }
        return false;
    }


    public void printAll(){
        if (count == 0){
            System.out.println("gym is empty.");
        }

        for (int i=0 ; i< count ; i++){
            System.out.println(members[i]);
        }
    }

}
