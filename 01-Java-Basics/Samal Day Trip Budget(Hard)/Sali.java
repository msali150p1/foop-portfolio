import java.util.Scanner;

public class Sali{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        int people = input.nextInt();
        int travelTime = input.nextInt();
        double budget = input.nextDouble();
        
        double boatFare = people * 30 * 2;
        double entranceFee = people * 150;
        double cottage = 1500;
        double total = boatFare + entranceFee + cottage;
        double perPerson = total / people;
        int hours = travelTime / 60;
        int minutes = travelTime % 60;
        boolean withBudget = perPerson <= budget;
        
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.println("Leader: " + name);
        System.out.println("Group Size: " + people);
        System.out.printf("%-14s%12s%n" ,"Item" , "Amount(P)");
        System.out.printf( "%-14s%12.2f%n" ,"Boat Fare", boatFare);
        System.out.printf("%-14s%12.2f%n" , "Entrance Fee", entranceFee);
        System.out.printf("%-14s%12.2f%n" , "Cottage", cottage);
        System.out.printf("%-14s%12.2f%n" ,"Total", total);
        System.out.printf("%-14s%12.2f%n" ,"Per Person", perPerson);
        System.out.println("Travel Time: " + hours + " hr " + minutes + " min ");
        System.out.println("Within Budget: " + withBudget);
        
        input.close();
        
    }
}