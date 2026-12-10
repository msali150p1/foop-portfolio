import java.util.Scanner;

public class Sali{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        char choice = input.next().charAt(0);
        
        double minimumFare = 13.00;
        double discountFare = minimumFare - (minimumFare * 0.20);
        double normalFare = 0;
        
        if (choice == 'S'){
            System.out.println("Passenger: Student");
            normalFare = discountFare;
        } else if (choice == 'C'){
            System.out.println("Passenger: Senior Citizen");
            normalFare = discountFare;
        } else if(choice == 'P'){
            System.out.println("Passenger: PWD");
            normalFare = discountFare;
        } else if(choice == 'R'){
            System.out.println("Passenger: Regular");
            normalFare = minimumFare;    
        }
         
        System.out.printf("Fare: P%.2f", normalFare);
        
        input.close();
        
    }
}