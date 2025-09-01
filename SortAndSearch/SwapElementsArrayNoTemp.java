
package SortAndSearch;

import java.util.Arrays;


public class SwapElementsArrayNoTemp {

   
    public static void main(String[] args) {
        int [] numbers = {1, 5, 9};
        System.out.println(Arrays.toString(numbers));
        
        //make the swap between 1 and 9
        //1.
        numbers[0] = numbers[0] - numbers [2]; //1 - 9 = -8
        
        //2.
        numbers [2] = numbers [2] + numbers [0]; //9 - 8 = 1
        
        //3.
        numbers [0] = numbers [2] - numbers [0]; //1 -(-8) = 9
        
        System.out.println(Arrays.toString(numbers));
        
    }
    
}
