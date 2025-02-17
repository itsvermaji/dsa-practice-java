package org.example;

import java.io.IOException;
import java.util.Scanner;

abstract public class File {
    public Scanner sc;
    public File(Scanner sc) {
        this.sc = sc;
    }

    public abstract void solve() throws IOException;
}
