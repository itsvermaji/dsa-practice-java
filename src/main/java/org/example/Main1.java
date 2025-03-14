package org.example;

import java.io.FileNotFoundException;
import java.text.MessageFormat;
import java.util.Scanner;


//{ Driver Code Starts
import java.util.*;
import java.io.*;
import java.lang.*;

public class Main1 {
    public static String outputFile = "Output.txt";
    public static String inputFile = "Input.txt";
    private static Scanner sc;

    public static void main(String[] args) throws IOException {
        FileInputStream stream = new FileInputStream(inputFile);
        System.setIn(stream);
        sc = new Scanner(System.in);

//
        PrintStream o = new PrintStream(outputFile);
        System.setOut(o);


    }

}
