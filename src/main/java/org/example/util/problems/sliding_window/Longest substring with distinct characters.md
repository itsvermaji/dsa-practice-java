Problem: [Longest substring with distinct characters](https://www.geeksforgeeks.org/problems/longest-distinct-characters-in-string5848/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Solution {
    
    boolean isUniqueSubstr(int [] uniq) {  // -1 means new
        for(int i=0;i<26;i++)
            if(uniq[i] > 1) return false;
        return true;
    }
    
    
    public int longestUniqueSubstr(String s) {
        // code here
        int n = s.length();

        int [] uniqIdx = new int[26];
        for(int i=0;i<26;i++) uniqIdx[i] = 0;

        int first = 0;
        int last = -1;

        int ans = 0;
        while(first < n) {
            int letter = s.charAt(first) - 'a';
            uniqIdx[letter]++;

            if(uniqIdx[letter] > 1) {   // remove this first
                do {
                    uniqIdx[s.charAt(++last) - 'a']--;
                } while(last < first && uniqIdx[letter] > 1);
            }

            ans = Math.max(ans, first - last);
            first++;
        }

        return ans;
    }
}
```