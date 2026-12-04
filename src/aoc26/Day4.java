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
        
        // Part 1 (v2)
        String line = br.readLine();
        int totalLength = 0;
        while (line != null) {
            char[] barcode = line.toCharArray();
            LinkedList<String> solutionQueue = new LinkedList<>(Arrays.asList(COLORS));
            boolean solved = false;
            int len = 0;
            while (!solved) {
                String solution = solutionQueue.poll();
                /**/
                len = solution.length();
                boolean error = false;
                String candidate = new String();
                for (int i = 0; i < barcode.length && !error; i++) {
                    char c = barcode[i];
                    if (c != '?' && c != solution.charAt(i % len)) {
                        error = true;
                    } else {
                        candidate += solution.charAt(i % len);
                    }
                }
                if (candidate.length() >= solution.length()) {
                    for (String c : COLORS) {
                        solutionQueue.add(solution + c);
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
        
        // Part 2
        /*
        Per L in [1, barcode.length]:
            començam amb un codi amb ? a totes les posicions
            per cada lletra de barcode:
                si barcode és ?, avançam
                si no, solucio[i % L] <= barcode[i]
                    (si solucio encara era ?, agafam valor -> "unificació" hehe)
                si no unifica, següent L
        */
        
        fr = new FileReader("inputs/day4.txt");
        br = new BufferedReader(fr);
        
        char[] barcode = br.readAllAsString().replace("\n", "").toCharArray();
        
        int l = 0;
        boolean trobat = false;
        char[] solucio = null;
        while (!trobat) {
            l++;
            solucio = new char[l];
            for (int i = 0; i < l; i++) {
                solucio[i] = '?';
            }
            trobat = true; // serem optimistes
            for (int i = 0; i < barcode.length && trobat; i++) {
                if (barcode[i] == '?') {
                    // pass
                } else if (solucio[i % l] == '?') {
                    // pass, però agafa valor
                    solucio[i % l] = barcode[i];
                } else if (solucio[i % l] == barcode[i]) {
                    // pass
                } else {
                    trobat = false;
                }
            }
        }
        
        System.out.println(solucio);
        System.out.println(solucio.length);
        
        br.close();
        fr.close();
    }
    
}
