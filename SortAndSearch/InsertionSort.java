package SortAndSearch;

import java.util.Arrays;


public class InsertionSort {

    public static void main(String[] args) {
       int [] array = RandomUnsortedArray.numbers(100000, 100000);
       System.out.println(Arrays.toString(array));
       
       array = insertionSort(array);
        System.out.println(Arrays.toString(array));
    }
    
    public static int[] insertionSort(int[] array) {
        int key, j;
        
        for (int i = 1; i < array.length; i++) {
            // Think of the key as our temp variable (item to be swapped)
            key = array[i];
            // j looks to it's left
            j = i - 1;
            
            while (j >= 0 && array[j] > key) {
                // Store the element to right in j (left)
                array[j + 1] = array[j];
                
                // Move j to the left
                j = j - 1;
            }
            // Leave the while loop (We know where to place j)
            array[j + 1] = key;  
        }
        
        return array;
    }
    
}