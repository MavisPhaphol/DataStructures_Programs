//// Name: Mavis Phaphol
//// Class: CS 3305/Section 03
//// Term: 2025 Spring
//// Instructor: Umama Tasnim
import java.util.*;
public class PrintReverseMavisPhaphol {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        String userInput="";
        String retry="";
        while(!retry.equalsIgnoreCase("N")) {//while retry does not equal no, it does the loop
            System.out.print("Entered string: ");
            userInput = scanner.nextLine(); //my input will be stored into this string variable
            printCharsReverse(userInput); //goes into the printCharsReverse method
            System.out.print("Try again (Y/N): ");
            retry=scanner.nextLine();
        }
        //System.out.println("Exit"); to confirm it leaving the loop
    }
    public static void printCharsReverse(String str) {
        if (str == null|| str.length() <=1) {
            System.out.println(str);
        }
        else {
            System.out.print(str.charAt(str.length() - 1));
            printCharsReverse(str.substring(0, str.length() - 1));
        }
    }
}

