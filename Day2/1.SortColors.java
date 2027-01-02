class Solution {
    public void sortZeroOneTwo(int[] nums) {
        int start = 0;
        int current = 0;
        int end = nums.length - 1;

        while (current <= end) {
            if (nums[current] == 0) {
                swap(nums, current, start);
                start++;
                current++;
            } else if (nums[current] == 1) {
                current++;
            } else {
                swap(nums, current, end);
                end--;
            }
        }
    }

    void swap(int[] nums, int a, int b) {
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp;
    }
}