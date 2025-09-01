
package SortAndSearch;

public class BinarySearchRecursion {

    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int target = 4;
        
        System.out.println(target + " was found at index " + binarySearch(array, target, 0, array.length - 1));
    }
    
    public static int binarySearch(int[] array, int target, int start, int end){
        int mid;
             
        while(start <= end){
            //find our new mid
            mid = (start + end) / 2;
            
            //if the target is the mid
            if (array[mid] == target) {
                return mid;
            } else if (array[mid] > target){ //if the mid is bigger than target
                end = binarySearch(array, target, start, mid-1);
            } else if (array[mid] < target) { //if the mid is smaller
                start = binarySearch(array, target, mid+1, end);
            }
        }
        //return -1 if we cannot find the element
        return -1;
    }
    
}
