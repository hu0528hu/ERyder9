import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.Iterator;

public class BikeService {

    private String emailAddress;
    private LocalDateTime tripStartTime;
    private boolean locationValid;
    private String location;
    
    UserRegistration user=new UserRegistration();
   

    LinkedList<ActiveRental> activeRentalsList=new LinkedList<>();

    //分析是否已经注册，返回车牌号 
    public String analyseRequest(boolean isRegisteredUser, String emailAddress, String location){
        if(isRegisteredUser){
            System.out.println("Welcome back,"+ emailAddress+"!");
        }else{
            System.out.println("You're not our registered user. Please consider registering.");
            user.registration();
        }

        return validate(location);
    }
    
    
    //显示可用自行车

    public void viewActiveRentals(){
        if(activeRentalsList.isEmpty()){
            System.out.println("No active rentals at the moment.\n");
        }else{
            System.out.println("Active Rentals:\n");
            for (ActiveRental a : activeRentalsList) {
                System.out.println("Bikes Currently In Use{");
                System.out.println("Bike ID:'"+a.getBikeID());
                System.out.println("User Email:'"+a.getUserEmail());
                System.out.println("Trip Start Time="+a.getTripStartTime()+"\n");
            }
        }
    }
    
    //预订自行车
    public void reserveBike(String bikeID){
        if(bikeID!=null){
            for (Bike b : BikeDatabase.bikes) {
                if(b.getBikeID().equals(bikeID)){
                    tripStartTime=b.getLastUsedTime();
                    b.setIsAvailable(false);
                    b.setLastUsedTime(tripStartTime);
                    System.out.println("Reserving the bike with ID:"+b.getBikeID());
                    System.out.println("Please follow the on-screen instructions to locate the bike and start your pleasant journey.\n");
                    ActiveRental activeRental=new ActiveRental(bikeID,emailAddress,tripStartTime);
                    activeRentalsList.add(activeRental);
                    break;
                
            
                }else{
                    System.out.println("Sorry, we’re unable to reserve a bike at this time. Please try again later.");

                    BikeRequest bi=new BikeRequest();
                    bi.setUserEmail(emailAddress);
                    bi.setLocation(location);
                    bi.setRequestTime(tripStartTime);

                    BikeRequest.bikeRequest.offer(bi);
                }
            }
    }
}

    //查询某个地点的车辆是否可用 
    public String validate(String location){
        for (Bike b : BikeDatabase.bikes) {
            if(b.getLocation().equals(location)){
                if(b.getIsAvailable()){
                    System.out.println("A bike is available at the location you requested.\n");
                    locationValid=true;
                    return b.getBikeID();
                }
            }
        }
        System.out.println("Sorry, no bikes are available at the location you requested. Please try again later.");

        return null;
    }

    //释放自行车 
    public void removeTrip(String bikeID){
        Iterator<ActiveRental> it=activeRentalsList.iterator();
        while (it.hasNext()) {
            ActiveRental a=it.next();
            if(a.getBikeID().equals(bikeID)){
                it.remove();
                break;
            }
        }

        for (Bike b : BikeDatabase.bikes) {
            if(b.getBikeID().equals(bikeID)){
                b.setIsAvailable(true);
                b.setLastUsedTime(LocalDateTime.now());
                System.out.println("Your trip has ended. Thank you for riding with us.\n");

                

                if(!BikeRequest.bikeRequest.isEmpty()){
                    BikeRequest.bikeRequest.remove();

                    ActiveRental ac=new ActiveRental(bikeID, emailAddress, tripStartTime);

                    activeRentalsList.add(ac);

                }
                break;
            }
        }
    }
    
    
}
