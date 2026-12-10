import java.util.Scanner;

public class SeatPlan{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int seatsInRow = input.nextInt();
        int seatsInColumn = input.nextInt();
        
        int seat = 1;
        for (int row = 1; row <= seatsInRow; row++) {
            System.out.println("Row " + row + ": ");
        for (int column = 1; column <= seatsInColumn; column++ ) {
            System.out.printf("%4d", seat);
            seat++;
        }
        
        System.out.println();
        
    }
    
    System.out.println("Total Seats: " + (seat - 1));
    input.close();
    }
}