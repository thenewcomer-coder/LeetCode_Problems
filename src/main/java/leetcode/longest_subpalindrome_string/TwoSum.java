package leetcode.longest_subpalindrome_string;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> intSet =  new HashMap<>();
        for(int num : nums){
            intSet.put(num,nums[num]);
        }
        
        for(int num : intSet.keySet()){
            if(intSet.containsValue(target - intSet.get(num))){
                return new int[] {num,target - num};
            }

        }
        return new int[] {};
    }
}
