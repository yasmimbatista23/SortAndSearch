
package SortAndSearch;

public class JumpSearch {

    public static void main(String[] args) {
        int[] array = {0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610};
        int target = 55;
        
        System.out.println(target + " found at index " + jumpSearch(array, target));
    }
    
    public static int jumpSearch(int[] array, int target){
        //determine the step value
        int step = (int)Math.sqrt(array.length);
        int previous = 0;
        
        //keep looping while arrat[step] is smaller than target or N
        while (array[Math.min(step, array.length)-1] < target) {
            //assign current step to previous
            previous = step;
            //take the next step up
            step += (int)Math.sqrt(array.length);
            
            //check if exceeded the size of array
            if (previous >= array.length) {
                return -1;
            }
        }
        //exit loop
        
        //if we get here, what we're looking fot could be behind us
        while(array[previous] <= target){ //this is linear search
            previous++; //avoid double checking the previous
            
            //check the current element
            if (array[previous] == target) {
                return previous;
            }
        }
        
        return -1; //if element is not found
    }
    
}
