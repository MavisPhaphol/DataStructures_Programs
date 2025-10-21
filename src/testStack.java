// Name: Mavis Phaphol
// Class: CS 3305/Section 3
// Term:  2025 Spring
// Instructor: Umama Tasnim
// Assignment: 3
import java.util.*;
public class testStack {
    public static void topToBottom(Stack<Integer> stack){ //top of stack first
        Stack<Integer> top=new Stack<>();
        while(!stack.isEmpty()){//this copies the stack into the top stack(temporary stack)
            top.push(stack.peek());
            stack.pop();
        }
        while(!top.isEmpty()){ //Prints out the stack then pop the values, moving to the bottom of the stack
            System.out.print(top.peek()+" ");
            top.pop();
        } //used this many times to print values of stack in other methods
    }

    public static void bottomToTop(Stack<Double> stack){ //referring from approach 1 in https://www.geeksforgeeks.org/print-stack-elements-from-bottom-to-top/#
        Stack<Double> temporary=new Stack<>();
        while (!stack.isEmpty()) {
            double value = stack.pop();
            temporary.push(value);
        }
        for(int i=0;i<=temporary.size()-1;i++){//in reverse order, starting from bottom of the stack
            double value= temporary.get(i);
            System.out.print(value+" ");
        }//used this in flipStack as well
    }

    public static void flipStack(Stack<String> stack){
        Stack<String> temp=new Stack<>();
        while (!stack.isEmpty()){
            String string = stack.pop();
            temp.push(string);
        }
        for(int i=0;i<=temp.size()-1;i++){
            String reversed=temp.get(i);
            System.out.print(reversed+" ");
        }
    }

    public static boolean searchStack(Stack<Integer> stack, int target){
        Stack<Integer> holder=new Stack<>();
        boolean targetFound = false;
        while(!stack.isEmpty()){ //searching for the target value as we go through the stack by popping
            int currentValue=stack.pop();
            if(currentValue==target){
                targetFound=true;
            }
            holder.push(currentValue); //to prevent losing any values while looking for the matching value
        }
        while(!holder.isEmpty()){
            stack.push(holder.pop());
        }
        return targetFound;
    }

    public static void main(String[]arg){
        Scanner scanner=new Scanner(System.in);
        int choice=0;
        Stack<Integer> integarStack=new Stack<>();
        Stack<Double> doubleStack=new Stack<>();
        Stack<String> stringStack=new Stack<>();
        Stack<Integer> searching=new Stack<>();
        while(choice!=5) {
            System.out.println("\n---MENU---\n1. Test function topToBottom with integer stack\n" +
                    "2. Test function bottomToTop with double stack\n" +
                    "3. Test function flipStack with string stack\n" +
                    "4. Test function searchStack with integer stack\n" +
                    "5. Exit program");
            System.out.print("Enter choice: ");
            choice=scanner.nextInt();
            scanner.nextLine();
            if(choice==1){//topToBottom
                Stack<Integer>temp=new Stack<>();
                System.out.print("Enter integers to push onto the stack (space-separated): ");
                String intValues=scanner.nextLine();
                String[] separatingValues=intValues.split(" ");
                for (int i= separatingValues.length-1;i>=0;i--){
                    int newValues=Integer.parseInt(separatingValues[i]);
                    integarStack.push(newValues);
                }
                while (!integarStack.isEmpty()){ //this copies the values from integer stack to temp stack
                    temp.push(integarStack.pop());
                }
                System.out.print("Stack content: ");
                while (!temp.isEmpty()){ //this prints out the int values that is placed into the temp stack
                    int current=temp.peek();
                    System.out.print(current+" ");
                    temp.pop();
                    integarStack.push(current);
                }
                System.out.print("\nFunction output: ");
                topToBottom(integarStack);
            }
            else if (choice==2){//bottomToTop

                System.out.print("Enter doubles to push onto the stack (space-separated): ");
                String doubleValues=scanner.nextLine();
                String[] separate=doubleValues.split(" ");
                for (int i= separate.length-1;i>=0;i--){ //this separates the value from an array with a space and then push into the doubleStack
                    double values=Double.parseDouble(separate[i]);
                    doubleStack.push(values);
                }
                System.out.print("Stack content: ");
                for(double value: doubleStack){
                    System.out.print(value+" ");
                }
                System.out.print("\nFunction output: ");
                bottomToTop(doubleStack); //calls the function from line 11
            }
            else if (choice==3){ //flipStack
                System.out.print("Enter strings to push onto the stack (space-separated): ");
                String string=scanner.nextLine();
                String[] separatingString=string.split(" ");
                for(int i= 0;i<=separatingString.length-1;i++){ //push string value to stringStack
                    String currentString=separatingString[i];
                    stringStack.push(currentString);
                }
                System.out.print("Stack content before calling flipStack: ");
                for(String stringValue: stringStack){
                    System.out.print(stringValue+" ");
                }
                System.out.print("\nStack content after calling flipStack: ");
                flipStack(stringStack);
            }
            else if(choice==4){//searchStack
                Stack<Integer> temp=new Stack<>();
                System.out.print("Enter integers to push onto the stack(space-separated): ");
                String input=scanner.nextLine();
                String[] toSeparate=input.split(" ");
                for (int i=toSeparate.length-1;i>=0;i--){ //convert string to int and push into integer stack
                    int values=Integer.parseInt(toSeparate[i]);
                    searching.push(values);
                }
                while(!searching.isEmpty()){
                    temp.push(searching.pop());
                }
                System.out.print("Stack content: ");
                while (!temp.isEmpty()){ //this prints out the int values that is placed into the temp stack
                    int current=temp.peek();
                    System.out.print(current+" ");
                    temp.pop();
                    searching.push(current);
                }
                System.out.print("\nEnter target value to search for: ");
                int target=scanner.nextInt();
                System.out.print("Function output: ");
                boolean found=searchStack(searching,target); //determines if its true or false, since it returns a boolean
                if(found){
                    System.out.print("true");
                }
                else{
                    System.out.print("false");
                }
            }
        }
        System.out.println("---EXITING---");
    }
}
