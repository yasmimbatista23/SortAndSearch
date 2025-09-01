
package SortAndSearch;

import java.util.Timer;

public class TimerProgram {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        long startTime = System.currentTimeMillis();
        
        for (int i = 0; i < 100000; i++) {
            System.out.println(i);
        }
        long estimatedTime = System.currentTimeMillis() - startTime;
        System.out.println("This took + " + (estimatedTime/1000) + " seconds.");
      
        
    }
    
}