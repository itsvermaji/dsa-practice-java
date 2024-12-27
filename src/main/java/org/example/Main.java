package org.example;

import java.io.*;
import java.util.Scanner;



public class Main {
    public static String outputFile = "Output.txt";
    public static String inputFile = "Input.txt";

    public static void main(String[] args) throws FileNotFoundException {
        FileInputStream stream = new FileInputStream(inputFile);
        System.setIn(stream);
        Scanner sc = new Scanner(System.in);

        PrintStream o = new PrintStream(outputFile);
        System.setOut(o);

        new Solution1(sc).solve();

    }
}
