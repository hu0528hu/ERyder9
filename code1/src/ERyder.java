public class ERyder {

    private final int normalValue=30;
    public static final String COMPANY_NAME="ERyder";
    public static final double BASE_FARE=1.0;
    public static final double PER_MINUTE_FARE=0.5; 

    private final String LINKED_ACCOUNT;
    private final String  LINKED_PHONE_NUMBER;

    private int totalUsageInMinutes;
    private double totalFare;

    private String bikeID;
    private int batterylevel;
    private boolean isAvailable;
    private double kmDriven;

    public  void ride(){
        if(isAvailable && batterylevel>=normalValue){
            System.out.println("The bike is available");
        }else{
            System.out.println("The bike is not available");
        }
      
    }

    public void printBikeDetails(){
        System.out.println("BikeID:                     "+bikeID);
        System.out.println("Battery level:              "+batterylevel);
        System.out.println("Availability:               "+isAvailable);
        System.out.println("Distance travelled in km:   "+kmDriven);
    }

    public void setBatterylevel(int batterylevel){
        if(batterylevel>=0 && batterylevel<=100){
            this.batterylevel=batterylevel;
        }else{
            System.out.println( "The batterylevel is wrong");
        }
    }

    private double calculateFare(int usageInMinutes){
       return BASE_FARE + (PER_MINUTE_FARE * usageInMinutes);
       
    }

    public void setTotalUsageInMinutes(int totalUsageInMinutes){
            this.totalUsageInMinutes=totalUsageInMinutes;
        }


    public void printRideDetails(int usageInMinutes){
        
        setTotalUsageInMinutes(usageInMinutes);
        totalFare=this.calculateFare( totalUsageInMinutes);

        System.out.println("linked account:          "+LINKED_ACCOUNT);
        System.out.println("linked phone number:     "+LINKED_PHONE_NUMBER);
        System.out.println("bike ID:                 "+bikeID);
        System.out.println("usage in minutes:        "+usageInMinutes);
        System.out.println("total fare:              "+totalFare);
    }

    

    public ERyder(String bikeID,int batterylevel,boolean isAvailable,double kmDriven){
        this.bikeID=bikeID;
        this.batterylevel=batterylevel;
        this.isAvailable=isAvailable;
        this.kmDriven=kmDriven;

        this.LINKED_PHONE_NUMBER="000000000";
        this.LINKED_ACCOUNT="user";
    }

    public ERyder(String bikeID,int batterylevel,boolean isAvailable,double kmDriven,String linkedAccount,String linkedPhoneNumber){
        this.bikeID=bikeID;
        this.batterylevel=batterylevel;
        this.isAvailable=isAvailable;
        this.kmDriven=kmDriven;

        this.LINKED_ACCOUNT=linkedAccount;
        this.LINKED_PHONE_NUMBER= linkedPhoneNumber;
    }


}


