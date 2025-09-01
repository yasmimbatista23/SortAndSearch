package SortAndSearch;

import java.util.Arrays;

public class TestingSortSearch {

    public static void main(String[] args) {
        int[] array = RandomUnsortedArray.numbers(5000000, 1000);
        System.out.println(Arrays.toString(array));
        
        AllSorts sort = new AllSorts();
        AllSearch search = new AllSearch();
        
        int[] array2 = sort.mergeSort(array);
        System.out.println(Arrays.toString(array2));
        
        int x = 100;
        System.out.println("Fond at index " + search.binSearch(array2, x));
        
        
    }
    
}