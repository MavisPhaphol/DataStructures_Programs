//// Name: Mavis Phaphol
//// Class: CS 3305/Section 03
//// Term: 2025 Spring
//// Instructor: Umama Tasnim
import java.util.*;
import java.text.DecimalFormat;
public class AverageGradeMavisPhaphol {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat decimalFormat = new DecimalFormat("#.00");
        int size;
        double[] gradeSlots;
        double average;
        String grades;
        String[] stringConvertToDouble;
        System.out.print("Class size: ");
        size = scanner.nextInt(); //get the amount of classes
        gradeSlots = new double[size];
        scanner.nextLine();

        System.out.print("Entered grades: "); //can take in all the grades in one line
        grades = scanner.nextLine();
        stringConvertToDouble = grades.split(" "); //splits the grades with spaces as a separator into String array

        for (int i = 0; i < gradeSlots.length; i++) {
            gradeSlots[i] = Double.parseDouble(stringConvertToDouble[i]); //converting String grade to double grade
        }
        average = computeAverage(gradeSlots, gradeSlots.length); //calculates the grade averages
        average=Math.round(average*100); //average is rounded up and multiplied by 100
        average/=100; //get the average back to its original format
        System.out.println("Class average: " + decimalFormat.format(average)); //match the hundredth decimal outputs from assignment pdf
    }

    public static double computeAverage(double[] numbers, int size) {
        if(size == 0){
            return 0;
        }
        else if(size == 1){
            return numbers[0];
        }
        return (computeAverage(numbers, size-1)*(size-1)+numbers[size-1])/size;
    }
}
