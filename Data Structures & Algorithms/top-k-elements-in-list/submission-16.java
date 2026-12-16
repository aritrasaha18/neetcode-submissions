class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i = 0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        List<Integer>[] list = new List[nums.length+1];
        for(int i = 0;i<list.length;i++){
            list[i] = new ArrayList<>();
        }
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            list[entry.getValue()].add(entry.getKey());
        }
        int[] res = new int[k];
        int count = 0;
        for(int i = list.length-1;i>=0;i--){
            for(int n:list[i]){
                if(count<k){
                    res[count] = n;
                    if(count==k){
                        return res;
                    }
                    count++;
                }
            }
        }
        return res;
    }
}
