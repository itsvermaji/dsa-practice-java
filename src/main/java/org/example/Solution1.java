package org.example;

import java.sql.Array;
import java.util.*;
import java.util.stream.Collectors;

public class Solution1 extends Solution {
    public Solution1(Scanner sc) {
        super(sc);
        this.sc = sc;

    }

    @Override
    public void solve() {
        Scanner sc = new Scanner(System.in);
        String inputString = sc.nextLine();

        int t = sc.nextInt();

        while(t-- > 0) {
            int n = sc.nextInt();
            int [] arr = new int[n];
            for(int i=0;i<n;i++) arr[i] = sc.nextInt();

            System.out.println("Array");
            for(int i=0;i<n;i++) System.out.print(arr[i] + " ");
            System.out.println();
        }


    }




}
