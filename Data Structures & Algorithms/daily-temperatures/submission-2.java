class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Stack<int[]> stack = new Stack();
        for(int i = 0;i<temperatures.length;i++){
            while(!stack.isEmpty() && stack.peek()[0]<temperatures[i]){
                int index = stack.pop()[1];
                result[index] = i-index;
            }
            stack.push(new int[]{temperatures[i],i});
        }
        return result;
    }
}
