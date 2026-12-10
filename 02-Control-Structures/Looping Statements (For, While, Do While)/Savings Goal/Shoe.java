import java.util.Scanner;

public class Shoe{
    public static void main(String[] args){
     Scanner input = new Scanner(System.in);
     
     String item = input.nextLine();
     double price = input.nextDouble();
     double savingsPerWeek = input.nextDouble();
     
     double totalSaved = 0;
     int weeks =0;
     
     while (totalSaved < price){
         totalSaved += savingsPerWeek;
         weeks++;
         
         System.out.printf("Week %d: P%.2f%n", weeks , totalSaved);
         }
         
         double extra = totalSaved - price;
         
         System.out.println("Item: " + item);
         System.out.println("Weeks Needed: " + weeks);
         System.out.printf("Extra Money: P%.2f%n", extra);
         
         input.close();
         
     }
}