/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aoc26;

import java.io.*;

/**
 *
 * @author Antoni
 */
public class Day1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        
        int[] counts = new int[1000];
        for (int i = 0; i < counts.length; i++) {
            counts[i] = 0;
        }
        
        FileReader fr = new FileReader("inputs/day1.txt");
        BufferedReader br = new BufferedReader(fr);
        
        String line = br.readLine();
        
        while (line != null) {
            int val = Integer.parseInt(line);
            counts[val]++;
            line = br.readLine();
        }
        
        br.close();
        fr.close();
        
        int[] top3Vals = {-1, -1, -1};
        int[] top3Counts = {0, 0, 0};
        
        int[] min3Vals = {-1, -1, -1};
        int[] min3Counts = {1000, 1000, 1000};
        
        for (int v = 0; v < counts.length; v++) {
            int c = counts[v];
            if (c == 0) continue;
            int i = 0;
            while (i < 3 && c < top3Counts[i]) {
                i++;
            }
            if (i < 3) {
                // feim lloc a la posició i per posar-hi v
                // j = on ha d'anar el que movem
                // quan j = i + 1 feim el darrer, per tant, j = i no s'ha de fer
                // i serà com a mínim 0, així que mai farem j - 1 < 0
                for (int j = 2; j > i; j--) {
                    top3Vals[j] = top3Vals[j - 1];
                    top3Counts[j] = top3Counts[j - 1];
                }
                top3Vals[i] = v;
                top3Counts[i] = c;
            }
            // PART 2
            i = 0;
            while (i < 3 && c > min3Counts[i]) {
                i++;
            }
            if (i < 3) {
                // feim lloc a la posició i per posar-hi v
                // j = on ha d'anar el que movem
                // quan j = i + 1 feim el darrer, per tant, j = i no s'ha de fer
                // i serà com a mínim 0, així que mai farem j - 1 < 0
                for (int j = 2; j > i; j--) {
                    min3Vals[j] = min3Vals[j - 1];
                    min3Counts[j] = min3Counts[j - 1];
                }
                min3Vals[i] = v;
                min3Counts[i] = c;
            }
        }
        
        long product = 1;
        for (int i = 0; i < 3; i++) {
            System.out.println("Val: " + top3Vals[i] + ", count: " + top3Counts[i]);
            product *= top3Vals[i];
        }
        
        System.out.println("Product: " + product);
        
        
        // PART 2
        product = 1;
        for (int i = 0; i < 3; i++) {
            System.out.println("Val: " + min3Vals[i] + ", count: " + min3Counts[i]);
            product *= min3Vals[i];
        }
        
        System.out.println("Product: " + product);
    }
    
}
