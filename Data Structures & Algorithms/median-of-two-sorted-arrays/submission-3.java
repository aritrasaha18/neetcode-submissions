class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] smaller;
        int[] larger;
        int totalLength = nums1.length+nums2.length;
        if(nums1.length<nums2.length){
            smaller = nums1;
            larger = nums2;
        }
        else{
            smaller = nums2;
            larger = nums1;
        }
        int left = 0;
        int right = smaller.length;
        while(left<=right){
            int partitionX = left+(right-left)/2;
            int partitionY = (totalLength+1)/2-partitionX;
            int l1,l2,r1,r2;
            if(partitionX==0){
                l1 = Integer.MIN_VALUE;
            }
            else{
                l1 = smaller[partitionX-1];
            }
            if(partitionX==smaller.length){
                r1 = Integer.MAX_VALUE;
            }
            else{
                r1 = smaller[partitionX];
            }
            if(partitionY==0){
                l2 = Integer.MIN_VALUE;
            }
            else{
                l2 = larger[partitionY-1];
            }
            if(partitionY==larger.length){
                r2 = Integer.MAX_VALUE;
            }
            else{
                r2 = larger[partitionY];
            }
            if(l1<=r2 && l2<=r1){
                if(totalLength%2!=0){
                    return Math.max(l1,l2);
                }
                else{
                    return (Math.max(l1,l2)+Math.min(r1,r2))/2.0;
                }
            }
            if(l1>r2){
                right = partitionX-1;
            }
            else{
                left = partitionX+1;
            }
        }
        return 0;
    }
}
