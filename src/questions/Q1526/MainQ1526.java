import questions.Q1526.Solution;

void main() {
    Solution s = new Solution();
    int[] target1 = {1,2,3,2,1};
    int[] target2 = {3,1,1,2};
    int[] target3 = {3,1,5,4,2};

    System.out.println(s.minNumberOperations(target1));
    System.out.println(s.minNumberOperations(target2));
    System.out.println(s.minNumberOperations(target3));
}