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
            
        