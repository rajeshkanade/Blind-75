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
