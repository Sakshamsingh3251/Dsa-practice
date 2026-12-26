class Solution {
    public double extremumRatioSum(int[] nums) {
       int n = nums.length;
       double sum = 0;
        for (int i = 0 ; i < n ; i++){
            int min = nums[i];
            int max = nums[i];
            for(int j = i ; j < n ; j++){
                // max = Math.max(max , nums[j]);
                // min = Math.min(min , nums[j]);
                if(nums[j] > max){
                    max = nums[j];
                }
                if(nums[j] < min){
                    min = nums[j];
                }
                sum += (double)max/min
            }
        }
        return sum;
    }
}
