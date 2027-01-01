class Solution {
    public int maxProduct(int[] nums) {
        int minProduct = nums[0];
        int maxProduct = nums[0];

        int maxFinal = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int prevMin = minProduct;
            int prevMax = maxProduct;

            minProduct = Math.min(nums[i], Math.min(prevMin * nums[i], prevMax * nums[i]));
            maxProduct = Math.max(nums[i], Math.max(prevMin * nums[i], prevMax * nums[i]));

            if (maxProduct > maxFinal) {
                maxFinal = maxProduct;
            }
        }

        return maxFinal;
    }
}