class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap();
        for(int i = 0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        PriorityQueue<Map.Entry<Integer, Integer>> pq = new PriorityQueue<>(
    (a, b) -> (a.getValue() - b.getValue()) // Comparator based on frequency
);

        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            if(pq.size()<k){
                pq.offer(entry);
            }
            else{
                if(entry.getValue()>pq.peek().getValue()){
                    pq.poll();
                    pq.offer(entry);
                }
            }
        }
        int[] res = new int[k];
        for(int i = 0;i<k;i++){
            res[i] = pq.poll().getKey();
        }
        return res;
    }
}
