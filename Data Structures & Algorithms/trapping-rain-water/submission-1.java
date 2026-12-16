class Solution {
    public int trap(int[] height) {
        if(height==null || height.length==0){
            return 0;
        }
        int n = height.length;
        int l = 0;
        int r = n-1;
        int maxLeft = height[l];
        int maxRight = height[r];
        int count = 0;
        while(l<r){
            if(maxLeft<maxRight){
                l++;
                maxLeft = Math.max(maxLeft,height[l]);
                count+=maxLeft-height[l];
            }
            else{
                r--;
                maxRight = Math.max(maxRight,height[r]);
                count+=maxRight-height[r];
            }
        }
        return count;
    }
}
