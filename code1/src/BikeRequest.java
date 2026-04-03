import java.time.LocalDateTime;
import java.util.ArrayDeque;
import java.util.Queue;

public class BikeRequest {
    private String userEmail;
    private String location;
    private LocalDateTime requestTime;

//getter

    public String getUserEmail(){
        return userEmail;
    }

    public String getLocation(){
        return location;
    }

    public LocalDateTime getRequestTime(){
        return requestTime;
    }

//setter

    public void setUserEmail(String userEmail){
        this.userEmail=userEmail;
    }

    public void setLocation(String location){
        this.location=location;
    }

    public void setRequestTime(LocalDateTime requestTime){
        this.requestTime=requestTime;
    }

@Override

    public String toString(){
        return "email address:"+userEmail+
               "location of the request:"+location+
               "time the request was made:"+requestTime;
    }

    public static Queue<BikeRequest>bikeRequest=new ArrayDeque<>();
}
