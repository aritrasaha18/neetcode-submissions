class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> result = new HashSet();
        Arrays.sort(nums);
        for(int i = 0;i<nums.length-2;i++){
            int target = nums[i];
            int left = i+1;
            int right = nums.length-1;
            while(left<right){
                if(target+nums[left]+nums[right]==0){
                    result.add(Arrays.asList(target,nums[left],nums[right]));
                }
                if(target+nums[left]+nums[right]>0){
                    right--;
                }
                else{
                    left++;
                }
            }
        }
        return new ArrayList(result);
    }
}
