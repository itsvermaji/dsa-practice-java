package org.example;

import java.io.*;
import java.util.Scanner;

public class Main {
    public static String outputFile = "Output.txt";
    public static String inputFile = "Input.txt";

    public static void main(String[] args) throws FileNotFoundException {
        System.setIn(new FileInputStream(inputFile));
        System.setOut(new PrintStream(outputFile));
        Scanner sc = new Scanner(System.in);

        new Solution3(sc).solve();
    }
}
