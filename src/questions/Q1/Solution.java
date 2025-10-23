package questions.Q1;

import java.util.HashMap;
import java.util.Map;

public class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> indexValue = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            int n = target - nums[i];
            if(indexValue.containsKey(n)) {
                return new int[] {indexValue.get(n), i};
            }
            indexValue.put(nums[i], i);
        }
        throw new IllegalArgumentException("No solution exists");
    }
}
