
package SortAndSearch;


public class SwapElementsNoArray {

    public static void main(String[] args) {
        int a = 7;
        int b = 2;
        
        System.out.println("a = " + a + " and b = " + b);
        
        //make the swap
        a = a - b; //7-2 = 5
        b = b + a; //2 + 5 = 7 DONE
        a = b - a; //7 - 5 = 2 DONE
        System.out.println("a = " + a + " and b = " + b);
    }
    
}
