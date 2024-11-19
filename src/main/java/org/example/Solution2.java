package org.example;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

public class Solution2 extends Solution {
    public Solution2(Scanner sc) {
        super(sc);
        this.sc = sc;

    }

    @Override
    public void solve() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = new int[n];
        for(int i=0;i<n;i++)
            arr[i] = sc.nextInt();


        // sorted
        Arrays.sort(arr);
        for(int i=0;i<n;i++)
            System.out.print(arr[i] + " ");
        System.out.println();

        // smallest
        System.out.println(arr[0]);

        // largest
        System.out.println(arr[arr.length - 1]);

        // average
        System.out.println(Arrays.stream(arr).average().getAsDouble());


        // without duplicates
        Arrays.stream(arr)
                .boxed()
                .collect(Collectors.toCollection(HashSet::new))
                .forEach(i -> System.out.print(i + " "));
        System.out.println();

    }
}