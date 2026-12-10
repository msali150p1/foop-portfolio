import java.util.Scanner;

public class BMI{
    public static void main(String [] args){
        
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        double weight = input.nextDouble();
        double height = input.nextDouble();
        
        
        final double lowest_normal = 18.5;
        final double overweight = 25.0;
        
        double heightM = height/100.0;
        double bmi = weight/ (heightM * heightM);
        boolean normal = bmi >=lowest_normal && bmi < overweight;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weight: %.2f kg%n" , weight);
        System.out.printf("Height: %.2f m%n", heightM);
        System.out.printf("BMI: %.2f%n" , bmi);
        System.out.printf("Normal BMI: %b%n", normal);
        
        input.close();
        
        
    }
    
    
}