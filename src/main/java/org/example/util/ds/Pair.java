package org.example.util.ds;

import java.util.Objects;

public class Pair implements Comparable<Pair>{
    public int left;
    public int right;

    public Pair(int left, int right) {
        this.left = left; this.right = right;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pair)) return false;
        var pair = (Pair) o;
        return left == pair.left && right == pair.right;
    }

    @Override
    public int hashCode() {
        return Objects.hash(left, right);
    }

    @Override
    public String toString() {
        return "Pair{" +
                "left=" + left +
                ", right=" + right +
                '}';
    }

    @Override
    public int compareTo(Pair o2) {
        return left - o2.left != 0 ? left - o2.left : right - o2.right;
    }
}