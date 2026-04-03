import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Stack;

public class RentalService {
    private boolean isRegisteredUser;
    private String emailAddress;
    private String location;
    private String bikeID;
    private boolean locationValid;

    public final static double BASE_FARE=3.0;

    BikeService u=new BikeService();
    ActiveRental activeRental;

    Scanner sc=new Scanner(System.in);

    public static Stack <ERyderLog> sta=new Stack<>();

    //模拟整个自行车租赁过程 
    public void simulateApplicationInput(RegisteredUsers r){
        System.out.println("This is the simulation of the e-bike rental process.");
        System.out.println("State if the user is a registered user (true/false):");
        isRegisteredUser=sc.nextBoolean();
        sc.nextLine();
        System.out.println("Enter the email address of the user:");
        emailAddress=sc.nextLine();
        
        System.out.println("Enter the location of the bike:");
        location=sc.nextLine();
        

        System.out.println("\nSimulating the analysis of the rental request.");

        bikeID=u.analyseRequest(isRegisteredUser, emailAddress, location);

        if(!locationValid){
            return;
        }

        System.out.println("Simulating e-bike reservation…");

        u.reserveBike(bikeID);

        System.out.println("Displaying the active rentals…");

        u.viewActiveRentals();

        System.out.println("Simulating the end of the trip…");

        u.removeTrip(bikeID);
        r.calculateFare(BASE_FARE);

        System.out.println("Displaying the active rentals after trip end…");

        u.viewActiveRentals();


        ERyderLog er=new ERyderLog();
        er.setLog(bikeID);
        er.setEvent(location);
        er.setTimestamp(LocalDateTime.now());

        sta.push(er);

    }

    public void ewSystemLogs(){
        Iterator<ERyderLog>it=sta.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
    
}
