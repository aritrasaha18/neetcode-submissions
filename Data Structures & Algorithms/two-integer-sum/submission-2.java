class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> res = new HashMap();
        int[] ans = new int[2];   
        for(int i = 0;i<nums.length;i++){
            if(!res.containsKey(target-nums[i])){
                res.put(nums[i],i);
            }
            else{
                ans[0] = res.get(target-nums[i]);
                ans[1] = i;
                return ans;
            }
        }
        return ans;
    }
}
