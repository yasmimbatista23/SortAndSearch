
package SortAndSearch;

public class SwappingElements {

    public static void main(String[] args) {
        int [] numbers = {1, 5, 9};
        System.out.println("Original: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Index " + i + " = " + numbers[i]);
        }
        
        //make the swap
        int temp = numbers[0]; //store the number 1 safely away
        numbers[0] = numbers[2]; //move the 9 to where 1 is
        numbers [2] = temp; //move the temp variable to its final spot
        
        System.out.println("\nSwapped Array");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Index " + i + " = " + numbers[i]);
        }
    }
    
}
