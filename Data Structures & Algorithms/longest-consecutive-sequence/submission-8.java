class Solution {
    public int longestConsecutive(int[] nums) {
        int max = 0;
        Set<Integer> list = new HashSet();
        for(int i = 0;i<nums.length;i++){
            list.add(nums[i]);
        }
        for(int i = 0;i<nums.length;i++){
            if(!list.contains(nums[i]-1)){
                int curr = nums[i];
                int count = 0;
                while(list.contains(curr)){
                    curr++;
                    count++;
                }
                max = Math.max(max,count);
            }
        }
        return max;
    }
}
