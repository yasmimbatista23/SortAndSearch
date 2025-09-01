
package SortAndSearch;

import java.util.Arrays;

public class MergeSortPrint {
    
    public static void main(String[] args) {
        int [] array = {5,4,3,2,1};
        System.out.println("Unsorted: " + Arrays.toString(array));
        
        array = mergeSort(array);
        System.out.println("Sorted: " + Arrays.toString(array));
    }
    
    //divide
    public static int[] mergeSort(int[] array){
        //base case (stop when array size is 1)
        if (array.length == 1){
            return array;
        }
        
        //make the split
        int mid = array.length / 2;
        
        //left array
        int [] left = new int[mid];
        
        //right array
        int [] right = new int[array.length - mid]; //5 - 2 = 3
        
        //populate arrays
        
        //left
        for (int i = 0; i < left.length; i++) {
            left[i] = array[i];
        }
        
        //right
        for (int j = 0; j < right.length; j++) {
            right[j] = array[j + mid]; //start populating the right side where the left one ends
        }
        
        //prepare to piece the arrays back together
        int[] result = new int[array.length];
        
        System.out.println("LEFT = " + Arrays.toString(left));
        System.out.println("RIGHT = " + Arrays.toString(right));
        
        //gradually continue do break down the arrays (recursion)
        left = mergeSort(left);
        right = mergeSort(right);
        
        //merge arrays back together
        result = merge(left, right);
        
        System.out.println("CURRENT ARRAY = " + Arrays.toString(result));
        
        return result;        
    }
    
    //conquer
    public static int[] merge(int[] left, int[] right){
        int [] result = new int[left.length + right.length];
        
        int resultPointer = 0, leftPointer = 0, rightPointer = 0;
        
        //while theres elements in left or right we merge
        while (leftPointer < left.length || rightPointer < right.length){
            //if there are elements in both left and right
            if (leftPointer < left.length && rightPointer < right.length) {
                //if the element if smaller than the right element
                if (left[leftPointer] < right[rightPointer]) {
                    result[resultPointer] = left[leftPointer];
                    leftPointer++;
                    resultPointer++;
                } else {
                    result[resultPointer] = right[rightPointer];
                    rightPointer++;
                    resultPointer++;
                }
            }
            //if theres only elements in the left array
            else if(leftPointer < left.length){
                result[resultPointer] = left[leftPointer];
                leftPointer++;
                resultPointer++;
            }
            
            //if theres only elements in the right array
            else if(rightPointer < right.length){
                result[resultPointer] = right[rightPointer];
                rightPointer++;
                resultPointer++;
            }
            
        }
        
        return result;
    }
    
}
