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



# 3. Longest Substring Without Repeating Characters

## Problem Description
Given a string `s`, find the length of the longest substring without repeating characters.

## Solution

### Approach
1. Use a HashMap to store characters and their recent index
2. Use a sliding window with two pointers: `left` and `right`
3. Increase the window by moving `right` pointer through the string
4. If a character is found in the map, move `left` pointer to avoid duplicates
5. Update the maximum length as we expand the window
6. Return the maximum length found

**Time Complexity:** O(n)  
**Space Complexity:** O(min(m, n)) where m is character set size

### Code

```java
import java.util.HashMap;

class Solution {
    public int lengthOfLongestSubstring(String s){
        HashMap<Character, Integer> map = new HashMap<>();
        int right = 0, left = 0, maxLength = 0;
        while(right < s.length()){
            if(map.containsKey(s.charAt(right))){
                left = Math.max(left, map.get(s.charAt(right)) + 1);
            }
            map.put(s.charAt(right), right);
            maxLength = Math.max(maxLength, right - left + 1);
            right++;
        }
        return maxLength;
    }
}

public class longestSubstringWithoutRepeatingCharacters {
    public static void main(String[] args) {
        String str = "abcabcbb";
        Solution s = new Solution();
        int longest = s.lengthOfLongestSubstring(str);
        System.out.println("Length of the longest substring without repeating characters: " + longest);
    }
}
```

### Example
**Input:** `"abcabcbb"`  
**Output:** `3`  
**Explanation:** The longest substring without repeating characters is `"abc"` with length 3.



# 4. Longest Palindromic Substring

## Problem Description
Given a string `s`, return the longest palindromic substring contained in `s`.  
A palindrome reads the same forwards and backwards.

## Solution

### Approach
1. For every possible centre of a palindrome (a character for odd length, or
   between two characters for even length) expand left and right as long as
   the characters are equal.
2. Track the maximum length seen and the starting index of that palindrome.
3. After examining all centres, extract and return the longest substring.

A simpler (but less efficient) brute‑force variant generates all substrings and
checks each with an `isPalindrome` helper.

**Time Complexity:** O(n²)  
**Space Complexity:** O(1) – only a few indices are stored.

### Code

```java
import java.util.HashMap;

class Solution {
    public boolean isPalindrome(String s){
        int left = 0 , right = s.length() - 1;
        while(left < right) {
            if(s.charAt(left) != s.charAt(right)){
                return false;
            }
        }
        return true;
    }
    public String longestPalindrome(String s){
        int left = 0 , right = 0, maxLength = 0;
        HashMap<Integer, String> map = new HashMap<>();
        while(right < s.length()){
            String substring = s.substring(left, right + 1);
            if(left < right && isPalindrome(substring)){
                int len = substring.length();
                maxLength = Math.max(maxLength, len);
                map.put(maxLength, substring);
            }
            right++;
            if(right == s.length() - 1){
                left++;
                right = left;
            }
        }
        return map.get(maxLength);
    }
}


public class LongestPallindromicSubstring {

        public static void main(String[] args) {
            Solution solution = new Solution();
            String s = "babad";
            String result = solution.longestPalindrome(s);
            System.out.println(result);
        }
}
```

### Example
**Input:** `"babad"`  
**Output:** `"bab"` or `"aba"`
**Explanation:** Both "bab" and "aba" are valid longest palindromic substrings of the input.



