import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class UserService {
  
    Scanner sc=new Scanner(System.in);

    List<RegisteredUsers> registeredUsers = new ArrayList<>();
    
    //添加
    public  RegisteredUsers addNewUsers(){
        int count;

        System.out.println("how many users do you would like to add:");
        count=sc.nextInt();

        RegisteredUsers user=new RegisteredUsers();

        sc.nextLine();
        for(int i=0;i<count;i++){
            
            String fullName;
            String emailAddress;
            String dateOfBirth;
            long  cardNumber;
            String cardProvider;
            String cardExpiryDate;
            int cvv;
            String userType;

            System.out.println("Enetr user's userType:");
            userType=sc.next();
            System.out.println("user"+i+1+":");
            System.out.println("Enter user's name:");
            fullName=sc.next();
            System.out.println("Enter user's emailAddress:");
            emailAddress=sc.next();
            System.out.println("Enter user's dateOdBirth:");
            dateOfBirth=sc.next();
            System.out.println("Enter user's cardNumber:");
            cardNumber=sc.nextLong();
            System.out.println("Enter user's cardProvider:");
            cardProvider=sc.next();
            System.out.println("Enter user's cardExpiryDate:");
            cardExpiryDate=sc.next();
            System.out.println("Enter user's cvv:");
            cvv=sc.nextInt();
            

            if (userType.equalsIgnoreCase("VIP")) {
                user = new VIPUser(fullName, emailAddress,dateOfBirth,cardNumber,
                    cardExpiryDate,cardProvider,cvv,userType);
                } 
            else {
                user = new RegularUser(fullName, emailAddress,dateOfBirth,cardNumber,
                    cardExpiryDate,cardProvider,cvv,userType);
                }

            registeredUsers.add(user);
            

            user.setFullName(fullName);
            user.setEmailAddress(emailAddress);
            user.setDateOfBirth(dateOfBirth);
            user.setCardNumber(cardNumber);
            user.setCardProvider(cardProvider);
            user.setCardExpiryDate(cardExpiryDate);
            user.setCvv(cvv);
            user.setUsertype(userType);

            for(int j=0;j<3;j++){
                String message;
                StringBuilder date=new StringBuilder("Date: ");

                System.out.println("About your last three trips");

                System.out.println("trip"+(j+1)+":");
                System.out.println("when( YYYY-MM-DD):");
                message=sc.next();
                date.append(message);

                System.out.println("What the source of that trip: (E.g.Source: NJIT Gate 5, Destination: Wending Square)");
                message=sc.nextLine();
                sc.nextLine();
                date.append(message);

                System.out.println("Fare that was paid by the user on that trip:");
                date.append( "Fare (€):");
                message=sc.next();
                date.append(message);

                System.out.println("Write your feedback:");
                message=sc.next();
                date.append(",feedback: ");
                date.append(message);
                 
                user.getLastThreeTrips()[j]=date.toString();

            }
        }
         return user;

    }

    //删除
    public void removeRegisteredUsers(){
        if(registeredUsers.isEmpty()){
            System.out.println("No registered users to remove.");
            return;
        }else{
            String address;
            boolean flag=false;

            System.out.println("Enter the email address of the user that wanted to be removed: ");
            address=sc.next();

            for (RegisteredUsers r : registeredUsers) {
                if((r.getEmailAddress()).equals(address)){
                    flag=true;
                    break;
                }
            }

            if (flag) {
                Iterator<RegisteredUsers> it=registeredUsers.iterator();
                while (it.hasNext()) {
                   RegisteredUsers user=it.next();
                   if(user.getEmailAddress().equals(address)){
                        it.remove();;
                   }
                }
                System.out.println("The address have been removed");
            }else{
                System.out.println();
            }
        }
    }
    
    //更新
     public void updateRegisteredUsers(){
        if(registeredUsers.isEmpty()){
            System.out.println("No registered users to remove.");
            return;
        }else{
            System.out.println("Enter the address you want to update:");
            boolean flag=false;
            String address;
            address=sc.next();
            int b=0;

            for (RegisteredUsers r : registeredUsers) {
                if((r.getEmailAddress()).equals(address)){
                    flag=true;
                    break;
                }
                b++;
            }

            if(flag){
                int result=-1;

                System.out.println("If you don't want to change the value, just enter 0");
                String fullName;
                System.out.println("Type new full name: (Press ENTER for no change)");
                result=sc.nextInt();

                if(result==-1){
                    fullName=sc.nextLine();
                    if(!fullName.isEmpty()){
                        (registeredUsers.get(b)).setFullName(fullName);
                    }
                }

                System.out.println("If you don't want to change the value, just enter 0");
                long cardNumber;
                System.out.println("Type new card number: (Press ENTER for no change)");
                result=sc.nextInt();

                if(result==-1){
                    cardNumber=sc.nextLong();
                    if(cardNumber!=0){
                        (registeredUsers.get(b)).setCardNumber(cardNumber);
                    }
                }

            }else{
                System.out.println("No user found with this email address.");
            }
        }
    }

    //检索?

    public void viewRegisteredUsers(){
        if(registeredUsers.isEmpty()){
            System.out.println("No registered users to display.");
            return;
        }else{
            int count=1;
            for(RegisteredUsers u:registeredUsers){
                
                System.out.println("user"+count+":");
                System.out.println(u.getFullName());
                System.out.println(u.getEmailAddress());
                System.out.println(u.getDateOfBirth());
                System.out.println(u.getCardNumber());
                System.out.println(u.getCardProvider());
                System.out.println(u.getCardExpiryDate());
                System.out.println(u.getCvv());
                System.out.println(u.getUsertype());
                for (String l : u.getLastThreeTrips()) {
                    System.out.println(l);
                }
                count++;
            }
        }
    }
    
}
