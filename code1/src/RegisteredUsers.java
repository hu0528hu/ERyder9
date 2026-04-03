public class  RegisteredUsers{

    private String fullName;
    private String emailAddress;
    private String dateOfBirth;
    private long  cardNumber;
    private String cardProvider;
    private String cardExpiryDate;
    private int cvv;
    private String userType;
    private String lastThreeTrips[];
//getter

    public String getFullName(){
        return fullName;
    }

    public String getEmailAddress(){
        return emailAddress;
    }

    public String getDateOfBirth(){
        return dateOfBirth;
    }

    public long getCardNumber(){
        return cardNumber;
    }

    public String getCardProvider(){
        return cardProvider;
    }

    public String getCardExpiryDate(){
        return cardExpiryDate;
    }

    public int getCvv(){
        return cvv;
    }

    public String getUsertype(){
        return userType;
    }

    public String[] getLastThreeTrips(){
        return lastThreeTrips;
    }

//setter

    public void setFullName(String fullname){
        this.fullName=fullname;
    }

    public void setEmailAddress(String emailAddress){
        this.emailAddress=emailAddress;
    }

    public void setDateOfBirth(String dateOfBirth){
        this.dateOfBirth=dateOfBirth;
    }

    public void setCardNumber(long cardNumber){
        this.cardNumber=cardNumber;
    }

    public void setCardProvider(String cardProvider){
        this.cardProvider=cardProvider;
    }

    public void setCardExpiryDate(String cardExpiryDate){
        this.cardExpiryDate=cardExpiryDate;
    }

    public void setCvv(int cvv){
        this.cvv=cvv;
    }

    public void setUsertype(String userType){
        this.userType=userType;
    }

    public void setLastThreeTrips(String[] lastThreeTrips){
        this.lastThreeTrips=lastThreeTrips;
    }

// constructor
    
    public RegisteredUsers(){
        this.lastThreeTrips=new String[3];
    }
    
    RegisteredUsers(String fullName, String emailAddress, String dateOfBirth, long cardNumber, 
        String cardExpiryDate, String cardProvider, int cvv, String userType){
            this.fullName=fullName;
            this.emailAddress=emailAddress;
            this.dateOfBirth=dateOfBirth;
            this.cardNumber=cardNumber;
            this.cardExpiryDate=cardExpiryDate;
            this.cardProvider=cardProvider;
            this.cvv=cvv;
            this.userType=userType;
        }

    public double calculateFare(double baseFare){
        return baseFare;
    }

    public void displayUserType(){
        System.out.println("Regular User");
    }
}