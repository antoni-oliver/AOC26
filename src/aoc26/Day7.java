/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aoc26;

import java.awt.Point;
import java.io.*;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Antoni
 */
public class Day7 {
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        // TODO code application logic here
        FileReader fr = new FileReader("inputs/day7.txt");
        BufferedReader br = new BufferedReader(fr);
        
        FileWriter fw = new FileWriter("inputs/day7kb.pl");
        BufferedWriter bw = new BufferedWriter(fw);
        
        final Pattern REGEX_AT = Pattern.compile("^(?<var1>[A-Z]+) is at (?<x>\\d+),(?<y>\\d+)$");
        final Pattern REGEX_FROM = Pattern.compile("^(?<var1>[A-Z]+) is (?<dxs>[+\\-])(?<dx>\\d+),(?<dys>[+\\-])(?<dy>\\d+) from (?<var2>[A-Z]+)$");
        final Pattern REGEX_BETWEEN = Pattern.compile("^(?<var1>[A-Z]+) is between (?<var2>[A-Z]+) and (?<var3>[A-Z]+)$");
        
        String line = br.readLine();
        
        LinkedList<String> prologList = new LinkedList<>();
        
        
        enum Op {
            AT, FROM, BETWEEN
        }
        record Hint(String v1, Op op, String v2, String v3, int x, int y) {};
        LinkedList<Hint> hints = new LinkedList<>();
        
        
        while (line != null) {
            String fact = "";
            Matcher m;
            m = REGEX_AT.matcher(line);
            if (m.matches()) {
                fact = String.format("  %1$sx #= %2$s, %1$sy #= %3$s", m.group("var1"), m.group("x"), m.group("y"));
                hints.add(new Hint(m.group("var1"), Op.AT, null, null, Integer.parseInt(m.group("x")), Integer.parseInt(m.group("y"))));
            } else {
                m = REGEX_FROM.matcher(line);
                if (m.matches()) {
                    fact = String.format("  %1$sx #= %2$sx + %3$s%4$s, %1$sy #= %2$sy + %5$s%6$s", m.group("var1"), m.group("var2"), m.group("dxs").equals("+") ? "" : "-", m.group("dx"), m.group("dys").equals("+") ? "" : "-", m.group("dy"));
                    hints.add(new Hint(m.group("var1"), Op.FROM, m.group("var2"), null, Integer.parseInt(m.group("dxs") + m.group("dx")), Integer.parseInt(m.group("dys") + m.group("dy"))));
                } else {
                    m = REGEX_BETWEEN.matcher(line);
                    if (m.matches()) {
                        fact = String.format("  %1$sx #= %2$sx - (%2$sx - %3$sx) // 2, %1$sy #= %2$sy - (%2$sy - %3$sy) // 2", m.group("var1"), m.group("var2"), m.group("var3"));
                        hints.add(new Hint(m.group("var1"), Op.BETWEEN, m.group("var2"), m.group("var3"), 0, 0));
                    } else {
                        System.err.println("Line " + line + " does not match??");
                    }
                }
            }
            prologList.add(fact);
            line = br.readLine();
        }
        
        bw.write(":- use_module(library(clpfd)).\n\n");
        bw.write("solve(SHOVELx, SHOVELy) :- \n");
        
        Iterator<String> it = prologList.iterator();
        String next = it.next();
        bw.write(next);
        while (it.hasNext()) {
            bw.write(",\n");
            next = it.next();
            bw.write(next);
        }
        bw.write(".\n");
        
        bw.close();
        fw.close();
        
        br.close();
        fr.close();
        
        HashMap<String,Point> vars = new HashMap<>();
        LinkedList<String> path = new LinkedList<String>();
        while (!hints.isEmpty()) {
            Hint h = hints.poll();
            
        }
        
    }
    
}
