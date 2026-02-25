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