package org.example.util.ds;

/**
 * References @see <a href="https://takeuforward.org/data-structure/kruskals-algorithm-minimum-spanning-tree-g-47/"> Reference 1</a>
 */
public interface DisjointSet {
    Boolean isConnected(int a, int b);

    void union_(int a, int b);

    int findParent(int a);
}
