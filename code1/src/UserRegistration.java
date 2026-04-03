import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class UserRegistration {

    public static final double VIP_DISCOUNT_UNDER_18_BIRTHDAY=25.0;
    public static final double VIP_DISCOUNT_UNDER_18=20.0;
    public static final double VIP_BASE_FEE =100.0;

    private String fullName;
    private String emailAddress;
    private String dateOfBirth;
    private long  cardNumber;
    private String cardProvider;
    private String cardExpiryDate;
    private double feeToCharge;
    private int cvv;
    private String userType;
    private boolean emailValid;
    private boolean minorAndBirthday;
    private boolean minor;
    private boolean ageValid;
    private boolean cardNumberValid;
    private boolean cardStillValid;
    private boolean validCVV;

    private int choice;

    Scanner sc=new Scanner(System.in);

    public void registration(){
        System.out.println("Welcome to the ERyder Registration.\r\n" + //
                        "Here are your two options:\r\n" + //
                        "1. Register as a Regular User\r\n" + //
                        "2. Register as a VIP User\r\n" + //
                        "Please enter your choice (1 or 2):");
        
        choice=sc.nextInt();
        
        if(choice==1){
            userType="Regular User";
        }else if(choice==2){
            userType="VIP User";
        }else{
            System.out.println("The number you entered is invalid.Please enter again.");
        }

        System.out.println("Enter your fullname:");
        fullName=sc.nextLine();
        sc.nextLine();

        System.out.println("Enter your email address:");
        emailAddress=sc.nextLine();
        sc.nextLine();
        emailValid=analyseEmail(emailAddress);

        System.out.println("Enter your date of birth (in the format YYYY-MM-DD):");
        dateOfBirth=sc.nextLine();
        sc.nextLine();
        LocalDate dob=LocalDate.parse(dateOfBirth);
        ageValid=analyseAge(dob);

        System.out.println("Enter your card number(only Visa, MasterCard, and \r\n" + //
                        "American Express cards are accepted):");
        cardNumber=sc.nextLong();
        sc.nextLine();
        cardNumberValid=analyseCardNumber(cardNumber);
        
        System.out.println(" Enter your card expiry date:");
        cardExpiryDate=sc.nextLine();
        sc.nextLine();
        cardStillValid=analyseCardExpiryDate(cardExpiryDate);

        System.out.println("Enter the card’s CVV:");
        cvv=sc.nextInt();
        sc.nextLine();
        validCVV=analyseCVV(cvv); 

        sc.close();

        finalCheckpoint();

    }

    private boolean analyseEmail(String number){
        boolean flag=true;
        if(flag=number.contains("@") && number.contains(".")){
            System.out.println("Email is valid");
            
        }else{
            System.out.println("Invalid email address. Going back to the start of the registration");
            flag=false;
            registration();
        }
        return flag;
    }
    
    private boolean analyseAge(LocalDate date){
        boolean flag4=true;
        boolean isBirthday=true;
        LocalDate startDate=(date);
        LocalDate endDate=LocalDate.now();
        Period diff=Period.between(startDate, endDate);
        int year=diff.getYears();
        
        if("VIP User".equals(userType)){
            if(endDate.getDayOfMonth()==date.getDayOfMonth()&& endDate.getMonth()==date.getMonth()){
                isBirthday=true;
               
            }
        }
             
        if(year>12 && year<=18){
            if(isBirthday){
                System.out.println("Happy Birthday!\r\n" + "You get 25% discount on the VIP subscription fee for being born today and being under 18!");
                minorAndBirthday=true;
            }else{
                System.out.println("You get 20% discount on the VIP subscription fee for being under 18!");
                minor=true;
            }
        }

        if(year<=12 || year>120){
            System.out.println("Looks like you are either too young or already dead. Sorry, you can’t be our user. Have a nice day");
            flag4=false;
            System.exit(0);
        }
        return flag4;
    }

    

    private boolean analyseCardNumber(long cardNumber){
        boolean flag1=true;
        
        String cardNumStr=Long.toString(cardNumber);
        int firstTwoDigits=Integer.parseInt(cardNumStr.substring(0,2));
        int firstFourDigits=Integer.parseInt(cardNumStr.substring(0, 4));

        if(cardNumStr.length()==13 ||cardNumStr.length()==15){
            if(cardNumStr.startsWith("4"));{
                cardProvider="VISA";
            }
        }else if(cardNumStr.length()==16){
            if((firstTwoDigits>=51 && firstTwoDigits<=55) || (firstFourDigits>=2221 &&firstFourDigits<=2720)){
                cardProvider="MasterCard";
            }
        }else if(cardNumStr.length()==15){
            if(cardNumStr.startsWith("34") || cardNumStr.startsWith("37")){
                cardProvider="American Express";
            }
        }else{
            System.out.println("Sorry, but we accept only VISA, MasterCard, or American Express cards. Please try again with a valid card.\r\n" + //
                                "Going back to the start of the registration.");
          
            flag1=false;
            registration();
        }
        
        return flag1;
    }

    private boolean analyseCardExpiryDate(String cardExpiryDate){
        boolean flag2=true;
        int month=Integer.parseInt(cardExpiryDate.substring(0, 2));
        int year=(Integer.parseInt(cardExpiryDate.substring(3, 5)))+2000;

        LocalDate currentDate=LocalDate.now();
        int currentYear=currentDate.getYear();
        int currentMonth=currentDate.getMonthValue();
        
        if((currentYear<year) || ((currentYear==year) && (month>=currentMonth))){
            System.out.println("The card is still valid");
        }else{
            System.out.println("Sorry, your card has expired. Please use a different card.\r\n" + //
                                "Going back to the start fo the registration process…");
            flag2=false;
            registration();
        }
        return flag2;
    }

    private boolean analyseCVV(int cvv){
        boolean flag3=true;
        String cvvStr=String.valueOf(cvv);

        if(((cardProvider.equals("American Express") && cvvStr.length()==4)) ||
           ((cardProvider.equals("VISA")) && (cvvStr.length()==3)) || 
           ((cardProvider.equals("MasterCard")) && (cvvStr.length()==3))){
            System.out.println("Card CVV is valid.");
           }else{
                System.out.println("Invalid CVV for the given card.\r\n" + //
                                "Going back to the start of the registration process.");
                flag3=false;
                registration();
           }
        return flag3;
       
    }

    private void finalCheckpoint(){
        if( emailValid==true && ageValid==true && cardNumberValid==true &&  cardStillValid==true && validCVV==true){
            chargeFees();
        }else{
            System.out.println("Sorry, your registration was unsuccessful due to the following reason(s)");

            if(emailValid==false){
                System.out.println(" Invalid email address");
            }

            if(ageValid==false){
                System.out.println(" Invalid age");
            }

            if(cardNumberValid==false){
                System.out.println(" Invalid card number");
            }

            if(cardStillValid==false){
                System.out.println(" Card has expired");
            }

            if(validCVV==false){
                System.out.println("Invalid CVV");
            }

            System.out.println("Going back to the start of the registration process.");
            registration();
        }
    }

    private void chargeFees(){
        if(minorAndBirthday){
            feeToCharge=VIP_BASE_FEE*0.75;
        }else if(minor){
            feeToCharge=VIP_BASE_FEE*0.8;
        }else{
            feeToCharge=VIP_BASE_FEE;
        }
        
        String cardNumStr=Long.toString(cardNumber);
        int startIndex=cardNumStr.length()-4;


        System.out.println("Thank you for your payment. \r\n" + //
                        "A fee of"+feeToCharge+"has been charged to your card ending with "+cardNumStr.substring(startIndex));
    }

    public String toString(){
        String cardNumberStr=Long.toString(cardNumber);
      
        String censoredPart=cardNumberStr.substring(0, (cardNumberStr.length()-4));
        censoredPart.replaceAll(".","*");

        int startIndex=cardNumberStr.length()-4;
        String lastFourDigits=cardNumberStr.substring(startIndex);

        String censoredNumber=censoredPart+lastFourDigits;

        return  "Registration successful! Here are your details:\r\n" + 
                "User Type:"+ userType + "\n"+
                "Full Name:"+ fullName  + "\n" +
                "Email Address: "+emailAddress + "\n"+
                "Date of Birth:"+dateOfBirth  + "\n"+
                "Card Number:"+censoredNumber + "\n"+
                "Card Provider:"+cardProvider  + "\n"+
                "Card Expiry Date:"+ cardExpiryDate +"\n";
    }
    }





