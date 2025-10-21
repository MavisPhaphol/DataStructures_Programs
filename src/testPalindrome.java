// Name: Mavis Phaphol
// Class: CS 3305/Section 03
// Term: Spring 2025
// Instructor: Umama Tasnim
// Assignment: 4
import java.util.*;
public class testPalindrome {
    //NOTE: I converted all the String user inputs into lower case, to ensure all letters are matching when testing for palindrome
    //      This way, it prevents the code from saying it is not palindrome due to the capitalization of matching letters.
    public static boolean characterByCharacter(String input){
        Queue<Character> queue=new LinkedList<>();
        boolean isPalindrome=true;
        //for String below, I use https://stackoverflow.com/questions/18830813/how-can-i-remove-punctuation-from-input-text-in-java
        //and https://docs.oracle.com/javase/9/docs/api/java/util/regex/Pattern.html so the punctuations doesn't affect the palindrome check
        String toLowerCase=input.toLowerCase().replaceAll("\\p{Punct}","").trim();
        for(char letter: toLowerCase.toCharArray()){ //letter by letter started from the beginning
            queue.add(letter);
        }
        for(int i=toLowerCase.length()-1;i>0;i--){//CHANGES MADE 3/7/25: removed the "=" sign
            char last=toLowerCase.charAt(i);
            char first=queue.poll(); //get and removes first element
            if(first!=last){ //compares the first and last characters to ensure if they are matching or not
                isPalindrome=false;
            }
            else{
                isPalindrome=true;
            }
        }
        return isPalindrome;
    }
    public static boolean wordByWord(String input){
        Queue<String> queue=new LinkedList<>();
        boolean isPalindrome=true;
        String lowerCaseString=input.trim().toLowerCase();
        String[] sentence=lowerCaseString.split(" ");
        for(String oneWord: sentence){ //queue adds word by word
            queue.add(oneWord);
        }
        for(int i=sentence.length-1;i>0;i--){ //CHANGES MADE 3/7/25: removed the "=" sign
            String firstWord=queue.poll(); //gets first word and remove it in original queue
            String lastWord=sentence[i]; //get the last word in the sentence array
            if(!firstWord.equals(lastWord)){ //checks to see if each word are matching
                isPalindrome=false;
            }
            else{
                isPalindrome=true;
            }
        }
        return isPalindrome;
    }
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        int options=0;
        boolean isPalindrome=false;
        while(options!=3){
            System.out.println("-----MENU-----\n1. Test character-by-character palindrome\n2. Test word-by-word palindrome" +
                    "\n3. Exit Program");
            System.out.print("Enter option number: ");
            options=scanner.nextInt();
            scanner.nextLine();
            if(options==1){
                System.out.print("You selected: Option 1\nYou entered: ");
                String userSentence=scanner.nextLine();
                isPalindrome=characterByCharacter(userSentence); //determines if it is palindrome or not
                if(isPalindrome){//if it is palindrome
                    System.out.println("Judgement: Palindrome");
                }
                else{
                    System.out.println("Judgement: Not Palindrome");
                }
            }
            else if(options==2){
                System.out.print("You selected: Option 2\nYou entered: ");
                String userSentence=scanner.nextLine();
                isPalindrome=wordByWord(userSentence); //determines if it is palindrome or not
                if(isPalindrome){//if it is palindrome
                    System.out.println("Judgement: Palindrome");
                }
                else{
                    System.out.println("Judgement: Not Palindrome");
                }
            }
        }
        System.out.println("-----EXITING-----");
    }
}
