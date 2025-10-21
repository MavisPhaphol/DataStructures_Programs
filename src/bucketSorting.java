// Name: Mavis Phaphol
// Class: CS 3305/Section03
// Term: Spring 2025
// Instructor: Umama Tasnim
// Assignment: 5
import java.util.*;
public class bucketSorting {
    public static void sorting(int[] arr){
        System.out.println("Unsorted Array: "+Arrays.toString(arr)); //Prints out the Unsorted Array
        int size=arr.length;
        if(size==0){
            return;
        }
        int maxRange=0;
        for (int number : arr) {
            if (number > maxRange) {
                maxRange = number; // if the current value is greater than max, the max is updated
            }
        }
        //creating buckets:
        ArrayList<Integer>[] bucket=new ArrayList[10]; //for values 0-9
        for(int i=0;i< bucket.length;i++){
            bucket[i]=new ArrayList<>();
        }
        for(int value: arr){//adding elements into buckets
            int index=(value* bucket.length)/(maxRange+1);//determines which elements are added for bucket(s)
            bucket[index].add(value);
        }
        for(int i=0;i<10;i++){ //reference from https://www.programiz.com/dsa/bucket-sort
            Collections.sort(bucket[i]);//sorting elements in each buckets
        }
        int newIndex=0;
        for(int i=0;i<10;i++){
            for(int j=0;j<bucket[i].size();j++){
                arr[newIndex++]=bucket[i].get(j); //putting sorted elements back into the array
            }
        }

        System.out.println("Sorted Array: "+Arrays.toString(arr));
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
        sorting(arr);
    }
}
