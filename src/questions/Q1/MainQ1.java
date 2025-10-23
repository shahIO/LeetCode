import questions.Q1.Solution;

void main() {
    Solution sol = new Solution();

    int[] nums = {3, 3};
    int target = 6;

    int[] result  = sol.twoSum(nums, target );

    System.out.println("[" + result[0] + "," + result[1] + "]");
}