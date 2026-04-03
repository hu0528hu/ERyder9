import java.time.LocalDateTime;

public class ERyderLog {
    private String log;
    private String event;
    private LocalDateTime timestamp;
    
//getter

    public String getLog(){
        return log;
    }

    public String getEvent(){
        return event;
    }

    public LocalDateTime getTimestamp(){
        return timestamp;
    }

//setter

    public void setLog(String log){
        this.log=log;
    }

    public void setEvent(String event){
        this.event=event;
    }

    public void setTimestamp(LocalDateTime timestamp){
        this.timestamp=timestamp;
    }

//tostring
    
    @Override
    public String toString(){
        return log +"- Bike with bikeID was rented by from at"+ event+timestamp;
    }
}
