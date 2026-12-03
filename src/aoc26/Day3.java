package aoc26;


import java.io.*;
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Antoni
 */
public class Day3 {
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        // TODO code application logic here
        FileReader fr = new FileReader("inputs/day3.txt");
        BufferedReader br = new BufferedReader(fr);
        
        List<String> lines = br.readAllLines();
        
        boolean[][] map = new boolean[lines.size()][];
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            map[i] = new boolean[line.length()];
            for (int j = 0; j < line.length(); j++) {
                System.out.print(line.charAt(j));
                map[i][j] = line.charAt(j) == '#';
            }
            System.out.println();
        }
        
        br.close();
        fr.close();
        
        final int FILES = map.length;
        final int COLUMNES = map[0].length;
        
        int total = 0;
        
        for (int fila = 0; fila < FILES; fila++) {
            for (int columna = 0; columna < COLUMNES; columna++) {
                if (map[fila][columna]) {
                    // Troba altre arbre a fila+i, col+i
                    // fila+i i col+i ha d'existir
                    for (int i = 1; fila + i < FILES && columna + i < COLUMNES; i++) {
                        if (map[fila + i][columna + i] && map[fila][columna + i] && map[fila + i][columna]) {
                            total++;
                            System.out.printf("(%d,%d) - (%d,%d)\n", fila, columna, fila+i, columna+i);
                        }
                    }
                }
            }
        }
        
        System.out.println("Total: " + total);
        
        final int TOTAL_CASELLES = FILES * COLUMNES;
        
        total = 0;
        for (int i = 0; i < TOTAL_CASELLES; i++) {
            int f1 = i / FILES;
            int c1 = i % FILES;
            if (map[f1][c1]) {
                // System.out.printf("(%d,%d)\n", f1, c1);

                for (int j = i + 1; j < TOTAL_CASELLES; j++) {
                    int f2 = j / FILES;
                    int c2 = j % FILES;
                    // per no comptar duplicats
                    if (c2 <= c1) continue;
                    if (map[f2][c2]) {
                        int df = f2 - f1;
                        int dc = c2 - c1;
                        // p3: f2 + dc, c2 - df
                        // p4: f1 + dc, c1 - df
                        int f3 = f2 + dc; int c3 = c2 - df;
                        if (f3 < FILES && c3 >= 0 && map[f3][c3]) {
                            int f4 = f1 + dc; int c4 = c1 - df;
                            if (f4 < FILES && c4 >= 0 && map[f4][c4]) {
                                total++;
                            }
                        }
                    }
                }
            }
        }
        System.out.println("Total part 2: " + total);

    }
    
}
