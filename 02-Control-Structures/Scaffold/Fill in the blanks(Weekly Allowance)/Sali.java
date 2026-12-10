import java.util.Scanner;

  public class Sali{
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    
    String name = input.nextLine();
    double weeklyallowance = input.nextDouble();
    
    double dailyallowance = weeklyallowance / 5;
    
    System.out.println("Name: "+ name);
    System.out.printf("Weekly Allowance: P%.2f%n", weeklyallowance);
    System.out.printf("Daily Allowance: P%.2f%n", dailyallowance);
    
    input.close();
 }
}