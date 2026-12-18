class Solution {
    public int trap(int[] height) {
        int left = 0;
        int right = height.length-1;
        int result = 0;
        int maxLeft = height[left];
        int maxRight = height[right];int index = 0;
        while(left<right){
            maxLeft = Math.max(maxLeft,height[left]);
            maxRight = Math.max(height[right],maxRight);
            int curr = Math.min(maxLeft,maxRight)-height[index];
            if(curr>0){
                result+=curr;
            }
            if(maxLeft<maxRight){
                left++;
                index = left;
            }
            else{
                right--;
                index = right;
            }
        }
        return result;
    }
}
