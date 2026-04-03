import java.time.LocalDateTime;

public class Bike {
    private String bikeID;
    private boolean isAvailable;
    private int batteryLevel;
    private LocalDateTime lastUsedTime;
    private String location;

    public Bike(String bikeID, boolean isAvailable, int batteryLevel, LocalDateTime lastUsedTime, String location){
        this.bikeID=bikeID;
        this.isAvailable=isAvailable;
        this.batteryLevel=batteryLevel;
        this.lastUsedTime=lastUsedTime;
        this.location=location;
    }

    public String getBikeID(){
        return bikeID;
    }

    public boolean getIsAvailable(){
        return isAvailable;
    }

    public int getBatterylevel(){
        return batteryLevel;
    }

    public LocalDateTime getLastUsedTime(){
        return lastUsedTime;
    }

    public String getLocation(){
        return location;
    }

    public void setBikeID(String bikeID){
        this.bikeID=bikeID;
    }

    public void setIsAvailable(boolean isAvailable){
        this.isAvailable=isAvailable;
    }

    public void setBatterylevel(int batteryLevel){
        this.batteryLevel=batteryLevel;
    }

    public void setLastUsedTime(LocalDateTime lastUsedTime){
        this.lastUsedTime=lastUsedTime;
    }

    public void setLocation(String location){
        this.location=location;
    }

    public String toString(){
        return "bikeID:"+bikeID+"isAvailable:"+isAvailable+"batteryLevel:"+batteryLevel+"lastUsedTime:"+lastUsedTime
        +"location:"+location;
    }
}
