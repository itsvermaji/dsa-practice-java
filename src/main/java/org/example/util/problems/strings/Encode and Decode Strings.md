Problem: [Encode and Decode Strings](https://neetcode.io/problems/string-encode-and-decode)

### Attempt
```java
class Solution {

    public String makeThreeDigit(int num) {
        String str = String.valueOf(num);
        if(str.length() < 3) {
            int left = 3 - str.length();
            for(int i=0;i<left;i++) {
                str = '0' + str;
            }
        }
        
        return str;
    }

    public String encode(String s[]) {
        // write your logic to encode the strings
        String ans = "";
        for(var str: s) {
            String len = makeThreeDigit(str.length());
            ans += len + str;
        }
        
        return ans;
    }

    public String[] decode(String s) {
        // write your logic to decode the string
        List<String> lis = new ArrayList<>();
        int idx = 0;
        
        while(idx < s.length()) {
            int len = Integer.parseInt(s.substring(idx, idx + 3));
            idx += 3;
            
            String str = s.substring(idx, idx + len);
            lis.add(str);
            idx += len;
        }
        
        return lis.stream().toArray(String[]::new);
    }
}
```

### Attempt 
```java
class Solution {
    List<Integer> lengths;

    public String encode(List<String> strs) {
        int len = strs.size();
        lengths = strs.stream()
                .map(i -> i.length())
                .collect(Collectors.toList());

        return String.join("", strs);
    }

    public List<String> decode(String str) {
        // lengths;
        List<String> result = new ArrayList<>();
        int idx = 0;
        
        for(int k=0;k < lengths.size();k++) {
            var builder = new StringBuilder();
            int till = idx + lengths.get(k);
            while(idx < till) {
                builder.append(str.charAt(idx));
                idx++;
            }

            result.add(builder.toString());
        }

        return result;
    }
}
```