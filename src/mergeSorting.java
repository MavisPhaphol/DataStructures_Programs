// Name: Mavis Phaphol
// Class: CS 3305/Section03
// Term: Spring 2025
// Instructor: Umama Tasnim
// Assignment: 5
import java.util.*;
public class mergeSorting {
    public static void mergeSort(int[] arr){ //reference from https://youtu.be/3j0SWDX4AtU?si=UU_MXZTKgneLrK39
        int size= arr.length;
        if(size<2){ //if the array is empty or single element
            return;
        }
        int middle=size/2;
        int[] leftArray=new int[middle]; //splitting the array into two
        int[] rightArray=new int[size-middle];

        int j=0; //for the second array while going through the arr once
        for(int i=0;i<size;i++){
            if (i<middle){
                leftArray[i]=arr[i];
            }
            if(i>=middle){
                rightArray[j]=arr[i];
                j++;
            }
        }
        //the recursive methods
        mergeSort(leftArray);
        mergeSort(rightArray);
        merging(leftArray,rightArray,arr); //merges the divided arrays together
    }
    public static void merging(int[] left, int[] right,int[] arr){ //also reference from https://youtu.be/3j0SWDX4AtU?si=UU_MXZTKgneLrK39
        int size= arr.length;
        int leftArraySize=size/2;
        int rightArraySize=size-leftArraySize;
        //three placeholders, one each for the arrays
        int leftIndex=0;
        int rightIndex=0;
        int index=0;
        while(leftIndex<leftArraySize&&rightIndex<rightArraySize){ //merging left array with the right array
            if(left[leftIndex]<right[rightIndex]){
                arr[index]=left[leftIndex];//current index of left array is added after comparing with the right array index
                leftIndex++;
            }
            else{
                arr[index]=right[rightIndex]; //if the index in the right array is less than the left, the right index is added to the array
                rightIndex++;
            }
            index++;
        }
        while(leftIndex<leftArraySize){ //merging only the left array
            arr[index]=left[leftIndex];
            leftIndex++;
            index++;
        }
        while(rightIndex<rightArraySize){ //merging only the right array (similar to the while loop above)
            arr[index]=right[rightIndex];
            rightIndex++;
            index++;
        }
    }
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter a set of numbers using comma and space (, ) to separate: ");
        String set=scanner.nextLine(); //Takes in user's input as Strings for array
        String[] numbers=set.split(", ");
        int[] arr=new int[numbers.length];
        for(int i=0;i< numbers.length;i++){ //converting string into int for array to sort
            arr[i]=Integer.parseInt(numbers[i]);
        }
        System.out.println("Unsorted Array: "+Arrays.toString(arr));
        mergeSort(arr);
        System.out.println("Sorted Array: "+Arrays.toString(arr));
    }
}
