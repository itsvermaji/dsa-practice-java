Problem: [Fractional Knapsack](https://www.geeksforgeeks.org/problems/fractional-knapsack-1587115620/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Pair {
    int first;
    int second;
    
    public Pair(int u, int v) {
        first = u;
        second = v;
    }
}

// User function Template for Java
class Solution {
    // Function to get the maximum total value in the knapsack.
    double fractionalKnapsack(List<Integer> val, List<Integer> wt, int capacity) {
        // code here
        int n = wt.size();
        Pair [] items = new Pair[n];
        for(int i=0;i<n;i++) {
            items[i] = new Pair(val.get(i), wt.get(i));
        }
        
        Comparator<Pair> compr = (Pair p1, Pair p2) -> {
            return Double.compare(1.0 * p1.first/p1.second, 1.0 * p2.first/p2.second);
        };
        
        Arrays.sort(items, compr.reversed());
        
        double result = 0;
        
        for(int i=0;i<n && capacity > 0;i++) {
            if(capacity >= items[i].second) {
                result += items[i].first;
                capacity -= items[i].second;
            } else {    // fraction
                result += 1.0 * capacity * items[i].first/items[i].second;
                capacity = 0;
            }
            
            // System.out.println(capacity + " " + result);
        }
        
        return result;
    }
}