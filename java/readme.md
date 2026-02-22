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



# 2. Two Sum

## Problem Description
Given an array of integers `nums` and an integer `target`, return the indices of the two numbers that add up to the target. You may assume that each input has exactly one solution, and you cannot use the same element twice.

## Solution

### Approach
1. Using hashmap to store the numbers and their index
2. For every number, check if its diff exists in hashmap
3. diff is calculated as target minus current number
4. If diff exists, return the indices of both numbers
5. If diff does not exist, add current number and its index to hashmap
6. Continue until we find the pair

**Time Complexity:** O(n)  
**Space Complexity:** O(n)

### Code

```java
import java.util.HashMap;

class Solution {
        public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i = 0 ; i < nums.length ; i++){
            int diff = target - nums[i];
            if(map.containsKey(diff)){
                return new int [] { map.get(diff), i};
            }
            map.put(nums[i], i);
        }
        return new int[] {};
    }
}


public class TwoSum {
    public static void main(String args[]) {
        int arr[] = {2,7,11,15};
        int target = 9;
        Solution s = new Solution();
        int result[] = s.twoSum(arr, target);
        for(int i : result){
            System.out.println(i);
        }
    }
}

```

### Example
**Input:** `nums = [2, 7, 11, 15]`, `target = 9`  
**Output:** `[0, 1]`  
**Explanation:** The numbers at indices 0 and 1 are 2 and 7, which add up to the target 9.