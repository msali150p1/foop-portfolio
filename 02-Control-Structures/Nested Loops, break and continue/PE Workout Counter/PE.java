import java.util.Scanner;

public class PE{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    
    String exercise = input.nextLine();
    int sets = input.nextInt();
    int reps = input.nextInt();
    
    System.out.println("Exercise: " + exercise);
    
    int totalreps = 0;
    for (int set = 1; set <= sets; set++){
        System.out.print("Set " + set + ":");
    for (int rep = 1; rep <= reps; rep++){
        System.out.print(" " + rep);
        totalreps++;
        
    }
    System.out.println();
    }
    System.out.println("Total Reps: " + totalreps);
    
    input.close();
    
    }
}