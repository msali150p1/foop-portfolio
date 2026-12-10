import java.util.Scanner;

public class Tracker{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    
    final int goal = 10000;
    
    int days = input.nextInt();
    
    int total = 0;
    int goalDays = 0;
    
    for (int day = 1; day <= days; day++){
        int steps = input.nextInt();
        
        System.out.println("Day " + day + ": " + steps + " steps");
        total += steps;
        if (steps >= goal){
            goalDays++;
        }
        
    }
        
        double average = (double) total / days;
        
        System.out.println("Total Steps: " + total);
        System.out.printf("Average Steps: %.2f%n", average);
        System.out.println("Days Goal Reached: " + goalDays);
        
        input.close();
    }
}