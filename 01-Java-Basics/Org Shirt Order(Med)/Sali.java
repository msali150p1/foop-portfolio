import java.util.Scanner;

public class Sali{
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        
        int shirts = input.nextInt();
        input.nextLine();
        String name = input.nextLine();
        String size = input.nextLine();
        double paid = input.nextDouble();
        
        final double price = 285.00;
        final int packSize = 5;
        
        char sizeInitial  = size.charAt(0);
        
        int packs = shirts / packSize;
        int loose = shirts % packSize;
        
        double total = shirts * price;
        double balance = total - paid;
        int percentPaid = (int) (paid / total * 100);
        boolean fullypaid = paid >= total;
        
        
        System.out.println("Buyer: " + name);
        System.out.println("Size: " + sizeInitial);
        System.out.println("Shirts: " + shirts);
        System.out.println("Packs of " + packSize + ":" + packs);
        System.out.println("Loose Shirts: " + loose);
        System.out.printf("Total Cost: P%.2f%n" , total);
        System.out.printf("Amount Paid: P%.2f%n", paid);
        System.out.printf("Balance: P%.2f%n", balance);
        System.out.println("Percent Paid: " + percentPaid + "%");
        System.out.println("Fully Paid: " + fullypaid);
        
     input.close();
    
    }
}