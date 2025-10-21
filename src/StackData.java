// Name: Mavis Phaphol
// Class: CS 3305/Section 3
// Term:  2025 Spring
// Instructor: Umama Tasnim
// Assignment: 3
// Renamed class from Stack to StackData, to prevent errors when testing the testStack
public class StackData { //referring from https://www.geeksforgeeks.org/implement-stack-using-array/
    int[] stackSize;
    int top;
    public StackData(int size) {
        stackSize = new int[size];
        top = -1;
    }
    boolean isEmpty() {
        return (top < 0);
    }
    int pop(){
        if (isEmpty()) {
            return 0; //stack is empty
        }
        else{
            return stackSize[top--]; //will pop the most recent value in the stack
        }
    }
    void push(int value){
        if (top >= stackSize.length - 1) {
            throw new RuntimeException(); //throws an error if top is greater than stackSize
        }
        else {
            stackSize[++top] = value; //push recent value in the stack
        }
    }
    int peek(){
        if(top<0){
            return 0;
        }
        else{
            return stackSize[top];//get the most recent value
        }
    }
}
