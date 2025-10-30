import questions.Q3354.Solution;

void main() {
    Solution s1 = new Solution();
    int[] nums1 = {1,0,2,0,3};
    int[] nums2 ={2,3,4,0,4,1,0};

    System.out.println(s1.countValidSelections(nums1));
    System.out.println(s1.countValidSelections(nums2));
}