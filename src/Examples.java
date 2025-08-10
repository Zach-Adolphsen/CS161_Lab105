/**
 *
 * @author Zachary Adolphsen
 * @version February 16, 2024
 */

public class Examples {
    
    // Returns the sum of the integers in given array.
    public static int example1(int[] arr){
        int n = arr.length, total = 0;
        for (int j = 0; j < n; j++)
            total += arr[j];
        return total;
    }
    
    // Returns the sum of the integers with even index in given array
    public static int example2(int[] arr){
        int n = arr.length, total = 0;
        for (int j = 0; j < n; j += 2)
            total += arr[j];
        return total;
    }
    
    // Returns the sum of the prefix sums of given array
    public static int example3(int[] arr){
        int n = arr.length, total = 0;
        for (int j = 0; j < n; j++)
            for (int k=0; k <= j; k++)
                total += arr[j];
        return total;
    }
    
    // Returns the sum of the prefix sums of given array
    public static int example4(int[] arr){
        int n = arr.length, prefix = 0; 
        int total = 0;
        for (int j = 0; j < n; j++){
            prefix += arr[j];
            total += prefix;
        }
        return total;
    }
    
    // Returns the number of times second array stores sum of prefix sums from first
    public static int example5(int[] first, int[] second){ //assume equal-length arrays
        int n = first.length, count = 0;
        for (int i = 0; i < n; i++){
            int total = 0;
            for (int j = 0; j < n; j++)
                for (int k = 0; k <= j; k++)
                    total += first[k];
            if (second[i] == total) 
                count++;
        }
        return count;
    }
}
