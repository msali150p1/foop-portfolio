import java.util.Scanner;

public class Ewallet{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    
    double balance = input.nextDouble();
    int choice;
    double amount;
    
    do {
        choice = input.nextInt();
        switch (choice){
            case 1:
                amount = input.nextDouble();
                balance += amount;
                System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", amount , balance);
                break;
                
            case 2:
                amount = input.nextDouble();
                if (balance >= amount){
                    balance -= amount;
                    System.out.printf("Payment: P%.2f%n | Balance: P%.2f%n", amount , balance);
                } else{
                    System.out.printf("Payment Declined. Not enough balance.");
                }
                
            break;
            
            case 3:
          System.out.printf("Balance: P%.2f%n" , balance);
                break;
                
            case 4:
                System.out.println("Thank You!");
                break;
                
            default:
                System.out.println("Invalid Choice");
                break;
                
        }
    }
    while (choice !=4);
    
    System.out.printf("Final Balance: P%.2f%n", balance);
    
    input.close();
    
    }
}