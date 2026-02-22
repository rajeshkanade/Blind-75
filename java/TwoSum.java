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
