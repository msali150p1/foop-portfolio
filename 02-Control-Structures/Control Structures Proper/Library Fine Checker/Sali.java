import java.util.Scanner;

public class Sali{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        char letter = input.next().charAt(0);
        int daysTillOverdue = input.nextInt();
        
        double ratePerDay;
        
        if (letter == 'R'){
            ratePerDay = 20.00;
        }
        
        else if (letter == 'F'){
            ratePerDay = 10.00;
        }
        
        else {
            ratePerDay = 5.00;
        }
        
        double fine = daysTillOverdue * ratePerDay;
        
        System.out.println("Borrower: " + name);
        System.out.println("Days Overdue: "+ daysTillOverdue);
        System.out.printf("Fine: P%.2f%n", fine);
        
        if (fine >= 100){
            System.out.println("Borrowing: Suspended");
        }
        
        else{
            System.out.println("Borrowing: Allowed");
        }
        
        input.close();
    }
}