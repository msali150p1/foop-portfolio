import java.util.Scanner;

public class TURON{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        final double price = 15.00;
        final int sold_out_limit = 120;
        
        int days = input.nextInt();
        
        int totalPieces = 0;
        int soldOutDays = 0;
        
        for (int day = 1; day <= days; day++){
            int pieces = input.nextInt();
            System.out.println("Day " + day + ": " + pieces + " pieces");
            
            totalPieces += pieces;
            
            if (pieces >= sold_out_limit){
                soldOutDays++;
            }
            
        }
            
            double sales = totalPieces * price;
            double average = (double) totalPieces / days;
            
            System.out.println("Total Pieces: " + totalPieces);
            System.out.printf("Total Sales: P%.2f%n", sales);
            System.out.printf("Average per Day: %.2f%n", average);
            System.out.println("Sold-Out Days: "  + soldOutDays);
            
        input.close();
    }
}