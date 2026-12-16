class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> result = new HashSet();
        int n = nums.length-1;
        for(int i = 0;i<nums.length-2;i++){
            int target = nums[i];
            int left = i+1;
            int right = n;
            while(left<right){
                if((target+nums[left]+nums[right])==0){
                    result.add(Arrays.asList(target,nums[left],nums[right]));
                    left++;
                    right--;
                }
                else if(target+nums[left]+nums[right]<0){
                    left++;
                }
                else{
                    right--;
                }
            }
        }
        System.out.println(result);
        List<List<Integer>> sum = new ArrayList();
        for(List<Integer> res:result){
            sum.add(res);
        }
        return sum;
    }
}
