class Solution {
    public int removeElement(int[] nums, int val) {
        int p = 0;
        int q = 0;
        while(q<nums.length){
            if(nums[q]!=val){
                int temp = nums[p];
                nums[p] = nums[q];
                nums[q] = temp;
                p++;
            }
            q++;
        }
        return p;
    }
}