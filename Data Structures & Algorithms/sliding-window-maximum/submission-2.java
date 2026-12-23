class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq = new ArrayDeque();
        int n = nums.length;
        int[] res = new int[n-k+1];
        int l = 0;
        int r = 0;
        while(r<n){
            while(!dq.isEmpty() && nums[r]>nums[dq.getLast()]){
                dq.pollLast();
            }
            dq.addLast(r);
            if (l > dq.getFirst()) {
                dq.removeFirst();
            }
            if((r+1)>=k){
                res[l] = nums[dq.getFirst()];
                l++;
            }
            r++;
        }
        return res;
    }
}
