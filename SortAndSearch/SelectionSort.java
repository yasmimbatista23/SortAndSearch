package SortAndSearch;

import java.util.Arrays;

public class SelectionSort {

    public static void main(String[] args) {
        int [] array = RandomUnsortedArray.numbers(100000, 100000);
        System.out.println(Arrays.toString(array));
        
        array = selectionSort(array);
        System.out.println(Arrays.toString(array));
    }
    
    public static int[] selectionSort(int[] array) {
        int min;
        for (int i = 0; i < array.length - 1; i++) {
            
            // Re-assign min
            min = i;
            
            // Nested loop to compare to our right
            for (int j = i + 1; j < array.length; j++) {
                // Check to see if we have a new min
                if(array[j] < array[min]) {
                    min = j;
                }
            }
            // Make the swap
            int temp = array[min];
            array[min] = array[i];
            array[i] = temp;
        }
        return array;
    }
    
}