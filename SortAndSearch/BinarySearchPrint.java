
package SortAndSearch;

public class BinarySearchPrint {

    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int target = 4;
        
        System.out.println(target + " was found at index " + binarySearch(array, target));
    }
    
    public static int binarySearch(int[] array, int target){
        int start = 0;
        int mid;
        int end = array.length - 1;
        
        while(start <= end){
            //find our new mid
            mid = (start + end) / 2;
            
            //print the current array
            System.out.print("[");
            for (int i = start; i <= end; i++) {
                System.out.print(array[i] + " ");
            }
            System.out.println("]");
            
            //if the target is the mid
            if (array[mid] == target) {
                return mid;
            } else if (array[mid] > target){ //if the mid is bigger than target
                end = mid - 1; //move the end down
            } else if (array[mid] < target) { //if the mid is smaller
                start = mid + 1;
            }
        }
        //return -1 if we cannot find the element
        return -1;
    }
    
}
