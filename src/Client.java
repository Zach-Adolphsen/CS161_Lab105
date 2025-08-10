/**
 *
 * @author Zachary Adolphsen
 * @version February 16, 2024
 * 
 *  Main class that times the results of N for each example method as well as creates the ASCII table is a correct format
 */

import java.util.Random;

public class Client {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        long[][] results = new long[14][6];
        int currentRow = 0;
        
        
        for(int N = 2; N < 30000; N *= 2){
            Random rand = new Random();
            int[] array = new int[N];
            
            results[currentRow][0] = N;
            
            long start1 = System.nanoTime();
                Examples.example1(array);
            long end1 = System.nanoTime();
            results[currentRow][1] = end1 - start1;
            
            
            long start2 = System.nanoTime();
                Examples.example2(array);
            long end2 = System.nanoTime();
            results[currentRow][2] = end2 - start2;
            
            long start3 = System.nanoTime();
                Examples.example3(array);
            long end3 = System.nanoTime();
            results[currentRow][3]= end3 - start3;
            
            long start4 = System.nanoTime();
                Examples.example4(array);
            long end4 = System.nanoTime();
            results[currentRow][4]= end4 - start4;
            
            long start5 = System.nanoTime();
                Examples.example5(array, array);
            long end5 = System.nanoTime();
            results[currentRow][5] = end5 - start5;
           
            currentRow++;
        }
                
        createTable(results);
        
    }
    
   
    private static void createTable(long[][] data){ // creates the ASCII table
        
        int[] colWidths = new int[data[0].length];
        
        for(int col = 0; col < colWidths.length; col++){ // loops through each column and finds the widest value and setes the whole column width to that specified value
            for(int row = 0; row < data.length; row++){
                String temp = String.format("%,d", data[row][col]);
                if(temp.length() > colWidths[col])
                    colWidths[col] = temp.length();
                
            }
        }
        
        String rowlines = "+";
        for(int col = 0; col < colWidths.length; col++){
            for(int i = 0; i < colWidths[col] + 4; i++){
                rowlines += "-";
            }
            rowlines += "+";
        }
        
        String[] formatters = new String[colWidths.length];
        for(int i = 0; i < colWidths.length; i++){
            formatters[i] = "|  %," + colWidths[i] + "d  ";
        }
        
        for(int row = 0; row < data.length; row++){
            System.out.println(rowlines);
            for(int col = 0; col < colWidths.length; col++){
                System.out.printf(formatters[col], data[row][col]);
            }
            System.out.println("|");
        }
        System.out.println(rowlines);
        
    }
}
