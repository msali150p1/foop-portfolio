import java.util.Scanner;

public class Sali{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        double writtenwork = input.nextDouble();
        double performanceTask = input.nextDouble();
        
        final double WrittenWork = 0.20;
        final double PerformanceTask = 0.50;
        final double exam = 0.30;
        final double passingGrade = 75.0;
        
        double gradebeforeExam= (writtenwork * WrittenWork) + (performanceTask * PerformanceTask);
        double scoreneedforExam = (passingGrade - gradebeforeExam) / exam;
        double highestGrade = gradebeforeExam + (100.0 * exam);
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Written Work: %.2f%n", writtenwork);
        System.out.printf("Performance Task: %.2f%n", performanceTask);
        System.out.printf("Grade Before Exam: %.2f%n", gradebeforeExam);
        System.out.printf("Exam Score Needed: %.2f%n", scoreneedforExam);
        System.out.printf("Highest Possible Grade: %.2f%n", highestGrade);
        
        input.close();
        
    }
}