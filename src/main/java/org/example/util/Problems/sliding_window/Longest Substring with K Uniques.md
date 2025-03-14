Problem: [Longest Substring with K Uniques](https://www.geeksforgeeks.org/problems/longest-k-unique-characters-substring0853/1)

```java
class Solution {
    
    int countUniques(int [] chars) {
        int cnt = 0;
        for(int i=0;i<26;i++) {
            if(chars[i] == 0) continue;
            else if(chars[i] > 0) cnt++;
        }
        
        return cnt;
    }
    
    public int longestkSubstr(String s, int k) {
        // code here
        int first = -1, last = -1;
        int n = s.length();
        int [] chars = new int[26];
        int ans = -1;
        int cnt = 0;
        while(first < n-1) {
            int letter;

            if(cnt <= k) {  // include char
                first++;
                letter = s.charAt(first) - 'a';
                chars[letter]++;
            } else {    // exclude char
                last++;
                letter = s.charAt(last) - 'a';
                chars[letter]--;
            }
            
            cnt = countUniques(chars);
            if(cnt == k)
                ans = Math.max(ans, first - last);
        }
        
        return ans;
    }
}
```