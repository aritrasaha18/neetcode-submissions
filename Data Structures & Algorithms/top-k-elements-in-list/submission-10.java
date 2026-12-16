class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i = 0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int[] result = new int[nums.length];
        List<List<Integer>> buckets = new ArrayList<>();
        for(int i = 0;i<=nums.length;i++){
            buckets.add(new ArrayList());
        }
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            buckets.get(entry.getValue()).add(entry.getKey());
        }
        int[] res = new int[k];
        int index = 0;
        for(int i = buckets.size()-1;i>=0;i--){
            for(int num:buckets.get(i)){
                if(index<k){
                    res[index] = num;
                    index++;
                }
            }
        }
        return res;
    }
}
