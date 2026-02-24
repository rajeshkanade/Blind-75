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

