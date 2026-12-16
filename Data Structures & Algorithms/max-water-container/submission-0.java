class Solution {
    public int maxArea(int[] heights) {
        int max = 0;
        for(int i = 0;i<heights.length;i++){
            for(int j = 0;j<heights.length;j++){
                max = Math.max(max,((j-i)*Math.min(heights[i],heights[j])));
            }
        }
        return max;
    }
}
