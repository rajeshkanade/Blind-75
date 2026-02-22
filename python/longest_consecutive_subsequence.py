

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
