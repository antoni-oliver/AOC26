/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aoc26;

import java.io.*;
import java.util.Arrays;
import java.util.LinkedList;

/**
 *
 * @author Antoni
 */
public class Day4 {

    final static String[] COLORS = {"r", "o", "y", "g", "b", "v"};
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        // TODO code application logic here
        FileReader fr = new FileReader("inputs/day4.txt");
        BufferedReader br = new BufferedReader(fr);
        
        String line = br.readLine();
        int totalLength = 0;
        while (line != null) {
            System.out.println(line);
            char[] barcode = line.toCharArray();
            LinkedList<String> solutionQueue = new LinkedList<>(Arrays.asList(COLORS));
            boolean solved = false;
            int len = 0;
            char[] candidate = new char[barcode.length];
            while (!solved) {
                String solution = solutionQueue.poll();
                for (String c : COLORS) {
                    solutionQueue.add(solution + c);
                }
                len = solution.length();
                boolean error = false;
                for (int i = 0; i < barcode.length && !error; i++) {
                    char c = barcode[i];
                    if (c != '?' && c != solution.charAt(i % len)) {
                        error = true;
                    }
                }
                if (!error) {
                    solved = true;
                }
            }
            totalLength += len;
            
            line = br.readLine();
        }
        
        br.close();
        fr.close();
        
        System.out.println("Total Length (part 1): " + totalLength);
    }
    
}
