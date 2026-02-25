class Solution: 
    def longestPalindrome(self , s : str) -> str:
        if not s : 
            return ""
        
        left = 0 
        right = 0
        max_len = 0
        dict : dict[int, str] = {}
        while right < len(s):
            sub_string = s[left:right + 1]
            if(left < right and sub_string == sub_string[::-1]):
                len = len(sub_string)
                max_len = max(max_len, len)
                dict[max_len] = sub_string
                right += 1
            if(right == len(s)): 
                left += 1
                right = left
        
        return dict[max_len]

if __name__ == "__main__":
    s = "babad"
    print(Solution().longestPalindrome(s))

