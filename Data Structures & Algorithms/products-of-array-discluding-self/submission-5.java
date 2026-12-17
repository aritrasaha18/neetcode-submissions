class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] result1 = new int[nums.length];
        result1[0] = 1;
        for(int i = 1;i<result1.length;i++){
            result1[i] = nums[i-1]*result1[i-1];
        }
        int[] result2 = new int[nums.length];
        result2[result2.length-1] = 1;
        for(int i = result2.length-2;i>=0;i--){
            result2[i] = nums[i+1]*result2[i+1];
        }
        for(int i = 0;i<nums.length;i++){
            result2[i] = result1[i]*result2[i];
        }
        return result2;
    }
}  
