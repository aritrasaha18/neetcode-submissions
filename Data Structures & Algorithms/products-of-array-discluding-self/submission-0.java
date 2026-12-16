// 1,1,2,8
//48,
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] right = new int[nums.length];
        right[0] = 1;
        for(int i = 1;i<nums.length;i++){
            right[i] = nums[i-1]*right[i-1];
        }
        int temp = 1;
        for(int i = nums.length-1;i>=0;i--){
            right[i] = right[i]*temp;
            temp*=nums[i];
        }
        return right;
    }
}  
