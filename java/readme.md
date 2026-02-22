# 1. Longest Consecutive Subsequence

## Problem Description
Find the length of the longest consecutive subsequence in an unsorted array.

## Solution

### Approach
1. HashSet to store the unique numbers
2. For every number, check if its previous number exists
3. If previous exists, assign that number to current number
4. Check if its next consecutive number exists in set
5. If yes, add count by one and number by one
6. Then check it with main count
7. If count is greater than previous count, then replace it

**Time Complexity:** O(n)  
**Space Complexity:** O(n)

### Code

```java
import java.util.*;

class Solution {
    public int longestConsecutive(int [] nums){
        if(nums.length == 0) return 0;
        HashSet<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }

        int cnt = 0;
        for(int s: set){
            if(!set.contains(s - 1)){
                int currCnt = 1;
                int currNo = s;
                while(set.contains(currNo + 1)){
                    currNo += 1;
                    currCnt +=1;
                }
                cnt = Math.max(cnt , currCnt);
            }
        }
        return cnt;
    }
}

class LongestConsecutiveSubsequence {
    public static void main(String args[]) {
        int arr[] = {0,3,7,2,5,8,4,6,0,1};
        Solution s = new Solution();
        int result = s.longestConsecutive(arr);
        System.out.println(result);
    }
}
```

### Example
**Input:** `[0,3,7,2,5,8,4,6,0,1]`  
**Output:** `9`  
**Explanation:** The longest consecutive subsequence is `[0,1,2,3,4,5,6,7,8]` with length 9.
