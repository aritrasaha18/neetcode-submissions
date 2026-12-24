class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length-1;
        int min = nums[0];
        int pivot = 0;
        while(left<=right){
            if (nums[left] < nums[right]) {
    if (nums[left] < min) {
        min = nums[left];
        pivot = left;
    }
    break;
}
            int mid = left+(right-left)/2;
            if(nums[mid]<min){
                min = nums[mid];
                pivot = mid;
            }
            if(nums[mid]>=nums[left]){
                left = mid+1;
            }
            else{
                right = mid-1;
            }
        }
        if(target>=nums[pivot] && target<=nums[nums.length-1]){
            left = pivot;
            right = nums.length-1;
        }
        else{
            left = 0;
            right = pivot-1;
        }
        while(left<=right){
            int mid = left+(right-left)/2;
            if(target==nums[mid]) return mid;
            if(target>nums[mid]){
                left=mid+1;
            }
            else{
                right = mid-1;
            }
        }
        return -1;
    }
}
