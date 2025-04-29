Problem: [Box Stacking](https://www.geeksforgeeks.org/problems/box-stacking/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card)

```java
class Box {
    int length;
    int width;
    int height;
    
    public Box(int a, int b, int c) {
        length = a; width = b; height = c;
    }
    
    @Override
    public String toString() {
        return String.format("[%d, %d, %d]", length, width, height);
    }
}

class Solution {

    // lcs approach
    public static int tabApproach(int [] height, int [] width, int [] length) {
        int n = height.length;

        List<Box> boxes = new ArrayList<>();
        for(int i=0;i<n;i++) {
            boxes.add(new Box(length[i], width[i], height[i]));
            boxes.add(new Box(width[i], length[i], height[i]));

            boxes.add(new Box(width[i], height[i], length[i]));
            boxes.add(new Box(height[i], width[i], length[i]));

            boxes.add(new Box(height[i], length[i], width[i]));
            boxes.add(new Box(length[i], height[i], width[i]));
        }

        Comparator<Box> compr = (b1, b2) -> b1.length * b1.width - b2.length * b2.width;

        boxes.sort(compr);

        int [] tab = new int[6 * n + 1];

        // for(var li: boxes) {
        //     System.out.println(li);
        // }

        int ans = 0;
        for(int i=1;i<=6 * n; i++) {
            tab[i] = boxes.get(i - 1).height;

            for(int j=1;j<=i;j++) {
                if(boxes.get(j-1).length < boxes.get(i-1).length &&
                        boxes.get(j-1).width < boxes.get(i-1).width &&
                        tab[j] + boxes.get(i-1).height > tab[i]) {
                    tab[i] = tab[j] + boxes.get(i-1).height;
                }
            }

            ans = Math.max(ans, tab[i]);
        }

        return ans;
    }

    public static int maxHeight(int[] height, int[] width, int[] length) {
        // Code here

        return tabApproach(height, width, length);
    }
}
```