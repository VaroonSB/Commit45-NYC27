class Solution {
    public List<Integer> majorityElementTwo(int[] nums) {
        int candidate1 = nums[0];
        int candidate2 = nums[0];

        int count1 = 0;
        int count2 = 0;

        for (int num : nums) {
            if (num == candidate1) {
                count1++;
            } else if (num == candidate2) {
                count2++;
            } else if (count1 == 0) {
                candidate1 = num;
                count1 = 1;
            } else if (count2 == 0) {
                candidate2 = num;
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }

        int verifiedCount1 = 0;
        int verifiedCount2 = 0;

        for (int num : nums) {
            if (num == candidate1) {
                verifiedCount1++;
            } else if (num == candidate2) {
                verifiedCount2++;
            }
        }

        List<Integer> result = new ArrayList<>();

        int threshold = nums.length / 3;

        if (verifiedCount1 > threshold) {
            result.add(candidate1);
        }

        if (candidate1 != candidate2 && verifiedCount2 > threshold) {
            result.add(candidate2);
        }

        return result;
    }
}