package SortAndSearch;

import java.io.*;
import java.util.*;

public class SortSearchAssign_ {

    public static void main(String[] args) {
        
        // START HERE
        
        
    }

    // Method which generates text file containing 1 million random numbers
    public static void createFile() 
    {
        // File to be created in default directory
        File file = new File("somanynumbers.txt");
        Random rng = new Random();
        int r;

        try {
            // Create the file
            PrintWriter output = new PrintWriter(file);

            // Write random numbers into a file
            for (int i = 0; i < 1000000; i++) 
            {
                // Genereates a random number in range of (0 - 100)
                r = rng.nextInt(101);
                output.write(r + ", ");
            }
            System.out.println("File created.");
            // Close file
            output.close();
        } 
        catch (FileNotFoundException ex) 
        {
            System.out.println("Cannot do that.");
        }
    }
    
    // STUDENT TODO
    public static int[] getArray()
    {
        
    }

}