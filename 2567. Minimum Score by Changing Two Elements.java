class Solution {
    public int minimizeSum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);

        int low = 0;//minimum absolute difference between any two integers can be 0 ( when  the elements must be same)
        //thats the only case so low must be zero.

        int high1 = nums[n-2] - nums[1];
        //this is the first case where we make the  1 -> 4(min) and 8 -> 7 (max) to get maximum absolute difference
        // in simple nums[1] -> nums[0] && nums[n-2] -> nums[n-1].
        int high2 = nums[n-3] - nums[0];
        //this is the second case where me make 5 as the max and 1 is the min arr[1,4,5,5,5]
        int high3 = nums[n-1] - nums[2];
        //this is the third case for high where we make 5 as the min to get maximum absolute diff
        //arr[5 , 5 ,5 , 7 ,8]
        //here we are minimizing the high to get minimum score.

        return low + Math.min(high1 , Math.min(high2 , high3));
    }
}
