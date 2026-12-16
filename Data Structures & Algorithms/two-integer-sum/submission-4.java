class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> map = new HashMap();
        for(int i = 0;i<nums.length;i++){
            if(!map.containsKey(target-nums[i])){
                map.put(nums[i],i);
            }
            else{
                int[] res = new int[2];
                res[1] = i;
                res[0] = map.get(target-nums[i]);
                return res;
            }
        }
        return new int[]{};
    }
}
