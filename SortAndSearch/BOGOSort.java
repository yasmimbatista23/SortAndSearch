package SortAndSearch;

import java.util.Arrays;

public class BOGOSort {

    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6, 8 , 7};
        System.out.println("Unsorted: " + Arrays.toString(array));
        
        array = bogoSort(array);
        System.out.println("Sorted: " + Arrays.toString(array));
    }
    
    public static int[] bogoSort(int[] array) {
        int attempts = 0;
        boolean isSorted = false;
        
        while (!isSorted) {
            int rng1 = (int)(Math.random() * array.length);
            int rng2 = (int)(Math.random() * array.length);
            
            // Swapping Elements
            int temp = array[rng1];
            array[rng1] = array[rng2];
            array[rng2] = temp;
            System.out.println("BOGO: " + Arrays.toString(array));
            
            // Check if array is in order yet
            for (int i = 0; i < array.length - 1; i++) {
                if (array[i] > array[i + 1]) {
                    isSorted = false;
                    break;
                } else {
                    isSorted = true;
                }
            }
            attempts++;
        }
        System.out.println("Number of attempts = " + attempts);
        return array;
    }
    
}