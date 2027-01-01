class Solution {
    public int maxSubArray(int[] nums) {
        int sum = 0;
        int best = nums[0];
        
        for(int right = 0; right < nums.length; right++){
            sum += nums[right];
            if(sum > best){
                best = sum;
            }
            if(sum < 0){
                sum = 0;
            }
        }
        return best;  
    }
}