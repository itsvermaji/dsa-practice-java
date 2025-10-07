package org.example.util.ds;

import java.util.Objects;

public class Tuple implements Comparable<Tuple> {
    public int a;
    public int b;
    public int c;

    public Tuple(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public int getA() {
        return a;
    }

    public int getB() {
        return b;
    }

    public int getC() {
        return c;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Tuple)) return false;

        var tuple = (Tuple) o;
        return a == tuple.a && b == tuple.b && c == tuple.c;
    }

    @Override
    public int hashCode() {
        return Objects.hash(a, b, c);
    }

    @Override
    public int compareTo(Tuple o) {
        return a - o.a;
    }

    @Override
    public String toString() {
        return "Tuple{" +
                "a=" + a +
                ", b=" + b +
                ", c=" + c +
                '}';
    }
}