package leetcode.longest_subpalindrome_string;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

import org.springframework.stereotype.Service;

@Service
public class TopKElements {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        List<Integer>[] result = new List[n + 1];
        int[] returnArray = new int[n + 1];
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                map.put(nums[i], map.get(nums[i]) + 1);
            } else {
                map.put(nums[i], 1);
            }
        }
        for (int key : map.keySet()) {
            if (result[map.get(key)] == null) {
                result[map.get(key)] = new ArrayList<>();
            }
            result[map.get(key)].add(key);
        }
        int count = 0;
        int indx = 0;
        for (int i = n; i >= 0; i--) {
            if (indx == k) {
                break;
            }
            if (result[i] == null) {
                continue;
            }
            for (int value : result[i]) {
                returnArray[count++] = value;
            }
            indx++;
        }
        int[] finalArr = new int[k];
        System.arraycopy(returnArray, 0, finalArr, 0, k);
        return finalArr;
    }

}
