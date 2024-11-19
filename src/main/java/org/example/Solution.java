package org.example;

import java.util.Scanner;

abstract public class Solution  {
    public Scanner sc;
    public Solution(Scanner sc) {
        this.sc = sc;
    }

    public abstract void solve();
}
