package leetcode.longest_subpalindrome_string;

import java.util.HashSet;

public class LongestConsecutiveSequence {

    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        HashSet<Integer> set = new HashSet<>();
        int longest = 0;

        for (int i = 0; i < n; i++) {
            set.add(nums[i]);
        }
        if (set.size() == 1) {
            return 1;
        }

        for (int num : set) {
            if (!set.contains(num - 1)) {
                int currentNum = num;
                int currentCount = 1;
                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    currentCount++;
                }
                // Keep your result array logic if you like
                if (currentCount > longest) {
                    longest = currentCount;
                }
            }
        }

        return longest;

    }

}
