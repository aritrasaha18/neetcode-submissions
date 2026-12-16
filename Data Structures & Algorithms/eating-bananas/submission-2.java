class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int max = 0;
        for(int i = 0;i<piles.length;i++){
            max = Math.max(max,piles[i]);
        }
        int right = max;
        while(left<=right){
            int mid = left+(right-left)/2;
            long totalTime = 0;
            for(int i = 0;i<piles.length;i++){
                totalTime += Math.ceil((double)piles[i]/mid);
            }
            if(totalTime<=h){
                max = mid;
                right = mid-1;
            }
            else{
                left = mid+1;
            }
        }
        return max;
    }
}
