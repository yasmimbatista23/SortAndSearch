package SortAndSearch;

import java.util.Arrays;


public class InsertionSortPrint {

    public static void main(String[] args) {
       int[] array = {64, 25, 12, 22, 11};
       System.out.println(Arrays.toString(array));
       
       array = insertionSort(array);
        System.out.println(Arrays.toString(array));
    }
    
    public static int[] insertionSort(int[] array) {
        int key, j;
        
        for (int i = 1; i < array.length; i++) {
            System.out.println("Back to Start: ");
            // Think of the key as our temp variable (item to be swapped)
            key = array[i];
            // j looks to it's left
            j = i - 1;
            
            while (j >= 0 && array[j] > key) {
                // Store the element to right in j (left)
                array[j + 1] = array[j];
                System.out.println(array[j] + " j is being shifted.");
                // Move j to the left
                j = j - 1;
            }
            System.out.println("Exit While Loop.");
            // Leave the while loop (We know where to place j)
            array[j + 1] = key;  
            System.out.println(key + " key is being shifted.");
            System.out.println(Arrays.toString(array));
        }
        
        return array;
    }
    
}