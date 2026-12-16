class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet();
        for(int i = 0;i<nums.length;i++){
            set.add(nums[i]);
        }
        int max = 0;
        for(int i = 0;i<nums.length;i++){
            if(!set.contains(nums[i]-1)){
                int curr = 0;
                int index = nums[i];
                while(set.contains(index)){
                    curr++;
                    index++;
                }
                max = Math.max(curr,max);
            }
        }
        return max;
    }
}
