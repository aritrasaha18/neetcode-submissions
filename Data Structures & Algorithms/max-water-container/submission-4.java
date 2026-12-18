class Solution {
    public int maxArea(int[] heights) {
        int l = 0;
        int r = heights.length-1;
        int max = 0;
        while(l<r){
            int maxHeight = Math.min(heights[l],heights[r]);
            int width = r-l;
            if(heights[l]>maxHeight){
                r--;
            }
            else{
                l++;
            }
            max = Math.max(max,(width*maxHeight));
        }
        return max;
    }
}
