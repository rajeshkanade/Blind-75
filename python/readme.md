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

```python

class Solution: 
    def consequtive_sequence(self , nums: list[int] ) -> int:
        hashset = set()
        if len(nums) == 0: 
            return 0
        
        for num in nums : 
            hashset.add(num)
        
        cnt = 0
        for num in nums : 
            if num - 1 not in hashset : 
                curr_cnt = 1
                curr_no = num
                while curr_no + 1 in hashset: 
                    curr_cnt += 1 
                    curr_no += 1
                cnt = max(curr_no , cnt)
                
        return cnt


nums = [0,3,7,2,5,8,4,6,0,1]

sol = Solution() 

result = sol.consequtive_sequence(nums)

print(result)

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
1. Using dictonary to store the numbers and their index
2. For every number, check if its diff exists in dictonary
3. diff is calculated as target minus current number
4. If diff exists, return the indices of both numbers
5. If diff does not exist, add current number and its index to dictonary
6. Continue until we find the pair

**Time Complexity:** O(n)  
**Space Complexity:** O(n)

### Code

```python
class Solution: 
    def two_sum(self , nums: list[int] , target: int) -> list[int] :
        map = {}
        for i in range(len(nums)) :
            diff = target - nums[i]
            if diff in map : 
                return [map[diff], i]
            
            map[nums[i]] = i
        
        return [-1, -1 ]
    

nums = [2,7,11,15]
target = 9
sol = Solution()
result = sol.two_sum(nums, target)
print(result)
            
        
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
1. Use a dic to store characters and their recent index
2. Use a sliding window with two pointers: `left` and `right`
3. Increase the window by moving `right` pointer through the string
4. If a character is found in the map, move `left` pointer to avoid duplicates
5. Update the maximum length as we expand the window
6. Return the maximum length found

**Time Complexity:** O(n)  
**Space Complexity:** O(min(m, n)) where m is character set size

### Code

```python
class Solution : 
    def length_of_longest_substring(self, s : str) -> int : 
        map  = {}
        right = 0 
        left = 0 
        max_length = 0
        while(right < len(s)) : 
            if s[right] in map : 
                left = max(left, map.get(s[right]) + 1)
            map[s[right]] = right
            max_length = max(max_length, right - left + 1)
            right += 1
        
        return max_length
    

str = "abcabcbb"
s = Solution()
result = s.length_of_longest_substring(str)
print("result:",result)


```

### Example
**Input:** `"abcabcbb"`  
**Output:** `3`  
**Explanation:** The longest substring without repeating characters is `"abc"` with length 3.

