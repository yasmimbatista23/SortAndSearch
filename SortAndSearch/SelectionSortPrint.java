package SortAndSearch;

import java.util.Arrays;

public class SelectionSortPrint {

    public static void main(String[] args) {
        int[] array = {64, 25, 12, 22, 11};
        System.out.println(Arrays.toString(array));
        
        array = selectionSort(array);
        System.out.println(Arrays.toString(array));
    }
    
    public static int[] selectionSort(int[] array) {
        int min;
        for (int i = 0; i < array.length - 1; i++) {
            System.out.println("Back to the start:");
            // Re-assign min
            min = i;
            
            // Nested loop to compare to our right
            for (int j = i + 1; j < array.length; j++) {
                // Check to see if we have a new min
                if(array[j] < array[min]) {
                    min = j;
                    System.out.println("New min found at index " + min);
                }
            }
            System.out.println("Settled on index " + min + " to swap. That is element " + array[min]);
            // Make the swap
            int temp = array[min];
            array[min] = array[i];
            array[i] = temp;
            System.out.println(Arrays.toString(array));
        }
        return array;
    }
    
}