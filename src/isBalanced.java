// Name: Mavis Phaphol
// Class: CS 3305/Section 3
// Term:  2025 Spring
// Instructor: Umama Tasnim
// Assignment: 3
// StackData is the Stack class, it is named this way due to inconvenience when creating/testing testStack class
public class isBalanced {
    public boolean isBalanced(String expression){
        boolean balanced=false;
        StackData stack = new StackData(expression.length());
        for(int i=0; i<expression.length(); i++){ //referring from https://stackoverflow.com/questions/23187539/java-balanced-expressions-check
            char symbol=expression.charAt(i);
            if (symbol=='[' || symbol=='(' || symbol=='{'){ //starting point to continue adding into stack
                stack.push(symbol);
            }
            else if(symbol==']'){
                if (stack.isEmpty() || stack.pop()!='['){ //if ']' was the first argument or if '[' is not the first argument
                    balanced=false;
                }
            }
            else if(symbol==')'){
                if(stack.isEmpty() || stack.pop()!='('){ //same as '['']' but with parentheses
                    balanced=false;
                }
            }
            else if(symbol=='}'){
                if(stack.isEmpty() || stack.pop()!='{'){ //same in this case just like prior expressions
                    balanced=false;
                }
            }
        }
        if(stack.isEmpty()){//went through the whole stack without errors
            balanced=true;
        }
        return balanced;
    }
    public static void main(String[] args){
        isBalanced balanced=new isBalanced();
        System.out.println(balanced.isBalanced("(())")); //True (works)
        System.out.println(balanced.isBalanced("{{[]}}")); //True (works)
        System.out.println(balanced.isBalanced("()[]{}")); //True (works)
        System.out.println(balanced.isBalanced("({[})")); //False (works)

    }
}
