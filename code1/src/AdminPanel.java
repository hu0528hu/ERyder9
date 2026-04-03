import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class AdminPanel {
    List<RegisteredUsers> registeredUsers = new ArrayList<>();
    Scanner sc=new Scanner(System.in);

    public RegisteredUsers r;

    UserService u=new UserService();

    //显示所有选项
    public void userManagementOptions(){
        int number;
        while (true) {
        System.out.println("Welcome to E-Ryder Admininstrator Panel.\r\n" + 
                        "What do you want to do?\r\n" + 
                        "1.  Add New Users\r\n"+   
                        "2.  View Registered Users\r\n" + 
                        "3.  Remove Registered Users\r\n" + 
                        "4.  Update Registered Users\r\n" + 
                        "5.  Demo the Bike Rental System\r\n"+
                        "6.  ViewSystem Logs\r\n"+
                        "7.  ManagePending Bike Requests\r\n"+
                        "8.  EXIT");

        
        number=sc.nextInt();
       

       
            
        
        switch (number) {
            case 1:
                r=u.addNewUsers();
                break;
            case 2:
                u.viewRegisteredUsers();
                break;
            case 3:
                u.removeRegisteredUsers();
                break;
            case 4:
                u.updateRegisteredUsers();
                break;
            case 8:
                System.exit(0);
            case 5:
                RentalService bike=new RentalService();
                bike.simulateApplicationInput(r);
                break;
            case 6:
                Iterator<ERyderLog>it=RentalService.sta.iterator();
                while (it.hasNext()) {
                    System.out.println("ID:");
                    System.out.println(it.next().getLog());
                    System.out.println("Location:");
                    System.out.println(it.next().getEvent());
                    System.out.println("Time:");
                    System.out.println(it.next().getTimestamp());
                }
                break;
            case 7:
                System.out.println("1 .View Queue");
                System.out.println("2. Update Queue");
                System.out.println("3. Exit");

                int choice=sc.nextInt();

                if(choice==1){
                    for (BikeRequest b : BikeRequest.bikeRequest) {
                        System.out.println("user email:");
                        System.out.println(b.getUserEmail());
                        System.out.println("Location:");
                        System.out.println(b.getLocation());
                        System.out.println("request time:");
                        System.out.println(b.getRequestTime());
                    }
                }else if(choice==2){
                    BikeRequest.bikeRequest.poll();
                }else if(choice==3){
                    System.exit(0);
                }

                break;


            default:
                System.out.println("Invalid choice. Please try again");
                continue;
        }
    }
    }
   

    
}
