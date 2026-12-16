class Solution {
    public int[] productExceptSelf(int[] nums) {
        // [1,1,2,8]
        // [48,24,6,1]
        // [48,24,12,8]
        int[] left = new int[nums.length];
        left[0] = 1;
        for(int i = 1;i<nums.length;i++){
            left[i] = left[i-1]*nums[i-1];
        }
        int prefix = 1;
        for(int i = nums.length-1;i>=0;i--){
            left[i] = prefix*left[i];
            prefix = prefix*nums[i];
        }
        return left;
    }
}  
