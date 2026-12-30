import java.util.Arrays;
class Solution {
    public int[] getConcatenation(int[] nums) {
        int newSize = nums.length*2;
        int[] newNums = Arrays.copyOf(nums, newSize);
        for (int i = 0; i < nums.length; i++){
            newNums[i + nums.length] = nums[i];
        }
        return newNums;
    }
}
