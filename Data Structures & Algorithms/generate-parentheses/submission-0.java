class Solution {
    List<String> result = new ArrayList();
    public List<String> generateParenthesis(int n) {
       dfs(0,0,"",n); 
       return result;
    }
    public void dfs(int left, int right, String temp,int n){
        if(left>n || right>n || left<right){
            return;
        }
        if(left==n && right==n){
            result.add(temp);
            return;
        }
        dfs(left+1,right,temp+"(",n);
        dfs(left,right+1,temp+")",n);
    }
}
