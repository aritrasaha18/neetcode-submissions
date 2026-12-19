class Solution {
    public int largestRectangleArea(int[] heights) {
        int[] rsn = new int[heights.length];
        int[] psn = new int[heights.length];
        Stack<Integer> stack = new Stack();
        for(int i = heights.length-1;i>=0;i--){
            while(!stack.isEmpty() && heights[stack.peek()]>=heights[i]){
                stack.pop();
            }
            if(stack.isEmpty()){
                rsn[i] = heights.length;
            }
            else{
                rsn[i] = stack.peek();
            }
            stack.push(i);
        }
        while(!stack.isEmpty()){
            stack.pop();
        }
        for(int i = 0;i<heights.length;i++){
            while(!stack.isEmpty() && heights[stack.peek()]>=heights[i]){
                stack.pop();
            }
            if(stack.isEmpty()){
                psn[i] = -1;
            }
            else{
                psn[i] = stack.peek();
            }
            stack.push(i);
        }
        int maxArea = 0;
        for(int i = 0;i<heights.length;i++){
            int area = (rsn[i]-psn[i]-1)*heights[i];
            maxArea = Math.max(maxArea,area);
        }
        return maxArea;
    }
}
