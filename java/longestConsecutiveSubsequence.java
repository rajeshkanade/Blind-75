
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