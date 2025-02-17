package org.example;

import java.util.*;
import java.lang.*;



//{ Driver Code Starts
// Initial Template for Java
import java.util.*;


// } Driver Code Ends
// User function Template for Java

class TopoSort {
    static int [] indegree = new int[26];
    static boolean [] present = new boolean[26];
    static boolean [] visited = new boolean[26];

    public static List<Integer> getToposort(List<List<Integer>> graph) {
        // will return empty list if the sequence is invalid
        Arrays.fill(indegree, 0);
        Arrays.fill(visited, false);

        for(int i=0;i<26;i++) {
            if(graph.get(i).isEmpty()) continue;

            present[i] = true;
            for(var v: graph.get(i)) {
                present[v] = true;
                indegree[v]++;
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        for(int i=0;i<26;i++)
            if(indegree[i] == 0 && present[i]) {
                queue.add(i);
            }

        List<Integer> result = new ArrayList<>();

        while(!queue.isEmpty()) {   // if cyclic
            int u = queue.poll();
            visited[u] = true;
            result.add(u);

            for(var v: graph.get(u)) {
                if(visited[v]) return List.of();

                indegree[v]--;
                if(indegree[v] == 0) queue.add(v);
            }
        }

        int cnt = 0;
        for(int i=0;i<26;i++) {
            if(present[i]) cnt++;
        }

        System.out.println(result);
        return cnt == result.size() ? result : List.of();
    }
}

class Solution {

    boolean [] letterUsed = new boolean[26];

    public String findOrder(String[] words) {
        // code here

        // mark all used letters
        for(var word: words) {
            for(char letter: word.toCharArray()) {
                letterUsed[letter - 'a'] = true;
            }
        }

        // create a graph first
        List<List<Integer>> graph = new ArrayList<>();
        for(int i=0;i<26;i++) graph.add(new ArrayList<>());
        int [] indegree = new int[26];
        Arrays.fill(indegree, 0);

        int n = words.length;
        for(int i=1;i<n;i++) {
            // special case
            boolean found = false;
            for(int j=0;j<Math.min(words[i-1].length(), words[i].length()); j++) {
                if(words[i-1].charAt(j) != words[i].charAt(j)) {    // there is edge from i-1 to i
                    int u = words[i-1].charAt(j) - 'a';
                    int v = words[i].charAt(j) - 'a';
                    indegree[v]++;
                    graph.get(u).add(v);
                    found = true;
                    break;
                }

                if(!found && words[i-1].length() > words[i].length())
                    return "";
            }
        }

        // create toposort.
        System.out.println(graph);
        List<Integer> ans = TopoSort.getToposort(graph);
        System.out.println(ans);

        // return the toposort and convert it into string
        int cnt = 0;
        for(int i=0;i<26;i++)
            if(letterUsed[i]) cnt++;

        if(ans.size() != cnt)  return "";

        var strBuilder = new StringBuilder();
        for(var i: ans) {
            strBuilder.append('a' + i);
        }

        return strBuilder.toString();
    }
}

//{ Driver Code Starts.

class GFG {
    private static boolean validate(String[] original, String order) {
        Map<Character, Integer> mp = new HashMap<>();
        for (String word : original) {
            for (char ch : word.toCharArray()) {
                mp.put(ch, 1);
            }
        }
        for (char ch : order.toCharArray()) {
            if (!mp.containsKey(ch)) {
                return false;
            }
            mp.remove(ch);
        }
        if (!mp.isEmpty()) {
            return false;
        }

        Map<Character, Integer> indexMap = new HashMap<>();
        for (int i = 0; i < order.length(); i++) {
            indexMap.put(order.charAt(i), i);
        }

        for (int i = 0; i < original.length - 1; i++) {
            String a = original[i];
            String b = original[i + 1];
            int k = 0, n = a.length(), m = b.length();

            while (k < n && k < m && a.charAt(k) == b.charAt(k)) {
                k++;
            }

            if (k < n && k < m &&
                    indexMap.get(a.charAt(k)) > indexMap.get(b.charAt(k))) {
                return false;
            }
            if (k != n && k == m) {
                return false;
            }
        }

        return true;
    }

    public static void main2() {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine()); // Number of test cases

        while (t-- > 0) {
            String[] words = sc.nextLine().split(" ");
            String[] original = Arrays.copyOf(words, words.length);

            Solution ob = new Solution();
            String order = ob.findOrder(words);

            if (order.isEmpty()) {
                System.out.println("\"\"");
            } else {
                System.out.println(validate(original, order) ? "true" : "false");
            }
            System.out.println("~");
        }

        sc.close();
    }
}

// } Driver Code Ends

public class File1 extends File {
    public File1(Scanner sc) {
        super(sc);
        this.sc = sc;
    }

    @Override
    public void solve() {
        GFG.main2();


    }








}
