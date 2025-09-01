
package SortAndSearch;

import java.util.Arrays;

public class BubbleSort {
    
    public static void main(String[] args) {
        int [] array = RandomUnsortedArray.numbers(100000, 100000);
        System.out.println("Unsorted array: " + Arrays.toString(array));
        
        array = bubbleSort(array);
        System.out.println("Sorted array: " + Arrays.toString(array));
    }
    
    public static int [] bubbleSort(int [] array){
        int temp;
        
        //outer loop (compares current value)
        for (int i = 0; i < array.length-1; i++) {
            //inner loop (compares to the right)
            for (int j = 0; j < array.length -i -1; j++) {
                //check if the element to the right is larger than the left
                if (array[j] > array[j+1]) {
                    //we make the swap
                    temp = array[j]; //store temp safely so does not get overriden
                    array[j] = array[j+1]; //move the right to the left
                    array[j+1] = temp; //move temp to its right place
                }
            }
        }
        return array;
    }
    
}
