import java.time.LocalDateTime;

public class ActiveRental {
    private String bikeID;
    private String userEmail;
    private LocalDateTime tripStartTime;

    public ActiveRental(String bikeID, String userEmail, LocalDateTime tripStartTime){
        this.tripStartTime=tripStartTime;
        this.bikeID=bikeID;
        this.userEmail=userEmail;
    }

    public String getBikeID(){
        return bikeID;
    }

    public String getUserEmail(){
        return userEmail;
    }

    public LocalDateTime getTripStartTime(){
        return tripStartTime;
    }

    public void setBikeID(String bikeID){
        this.bikeID=bikeID;
    }

    public void setUserEmail(String userEmail){
        this.userEmail=userEmail;
    }

    public void setTripStartTime(LocalDateTime tripStartTime){
        this.tripStartTime=tripStartTime;
    }

    public String toString(){
        return "bikeID:"+bikeID+"userEmail:"+userEmail+"tripStartTime:"+tripStartTime;
    }
}
