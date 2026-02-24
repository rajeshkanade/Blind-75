import java.util.HashMap;

class Solution {
     public int lengthOfLongestSubstring(String s){
        HashMap<Character, Integer> map = new HashMap<>();
        int right = 0 , left = 0 , maxLength = 0;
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
