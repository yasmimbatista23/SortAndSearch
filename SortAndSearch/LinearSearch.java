
package SortAndSearch;

public class LinearSearch {

    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int target = 4;
        
        System.out.println(target + " was found at index " + linearSearch(array,target));
    }
    
    public static int linearSearch(int[] array, int target){
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1; //if the target is not found return -1
    }
    
}
