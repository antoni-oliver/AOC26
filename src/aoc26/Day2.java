package aoc26;


import java.io.*;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Antoni
 */
public class Day2 {

    final static char[] PATTERN = "roygbv".toCharArray();
    final static char[] REVERSE = "rvbgyo".toCharArray();
    final static int LEN = PATTERN.length;
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        // TODO code application logic here
        FileReader fr = new FileReader("inputs/day2.txt");
        BufferedReader br = new BufferedReader(fr);
        
        int index = 0;
        int totalDistance = 0;
        /*
        Idea: comptar quants n'hi ha de cada.
        Si estam a un (començant per R), cadascun és +6
        En haver de canviar al següent (de la seqüència inversa), és -1
        */
        int[] count = new int[LEN];
        for (int i = 0; i < LEN; i++) {
            count[i] = 0;
        }
        
        int code = br.read();
        while (code != -1 && code != '\n') {
            char instruction = (char) code;
            System.out.println(instruction);
            
            // count
            int iCount = 0;
            while (iCount < LEN && REVERSE[iCount] != instruction) {
                iCount++;
            }
            if (iCount < LEN) {
                count[iCount]++;
            } else {
                throw new Error("??");
            }
            
            int distance = 1;
            index++;
            while (PATTERN[index % LEN] != instruction) {
                index++;
                distance++;
            }
            totalDistance += distance;
            
            code = br.read();
        }
        
        System.out.println("Total distance: " + totalDistance);
        
        int distanceRearranged = 1;
        for (int i = 0; i < LEN; i++) {
            distanceRearranged--; // no hauríem de restar si no en queden més
            distanceRearranged += LEN * count[i];
        }
        
        System.out.println("Distance rearranged: " + distanceRearranged);
        
        br.close();
        fr.close();
    }
    
}
