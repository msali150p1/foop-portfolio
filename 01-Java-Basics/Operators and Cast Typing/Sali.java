public class Sali{
   public static void main(String[] args){
     int seconds = 4000;
     int quiz_1 = 85;
     int quiz_2 = 90;
     int quiz_3= 78;
     
     int hours = seconds/3600;
     int remainMinutes = (seconds % 3600) / 60;
     int remainSeconds = seconds % 60;
     double average = (double)(quiz_1 + quiz_2 + quiz_3) / 3;
     boolean isItEven = seconds % 2 == 0;
     
     System.out.println(seconds + " seconds= " + hours + " hr " + remainMinutes + " min " + remainSeconds + " sec");
     System.out.println("Average of 85, 90, 78 = " + average);
     System.out.println("Is 4000 even? " + isItEven);
   }
}