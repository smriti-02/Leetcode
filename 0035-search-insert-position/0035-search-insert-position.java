class Solution {
    public int binary(int[]nums, int target, int high , int low , int mid){
        if(low >= high){
            if(nums[low] > target){
                return low;
            }
            else if(nums[low] < target){
                return high +1;
            }
        }
        if(nums[mid] > target){
            high = mid - 1;
            mid = low +(high - low)/2;
            return binary(nums, target, high, low, mid);
        }
        else if(nums[mid] < target){
            low = mid + 1;
            mid = low +(high - low)/2;
            return binary(nums, target, high, low, mid);
        }
        else{
            return mid;
        }
    }
    public int searchInsert(int[] nums, int target) {
        int high = nums.length -1;
        int low = 0;
        if(target< nums[0]){
            return 0;
        }
        if(target > nums[high]){
            return high +1;
        }
        int mid = low + (high - low)/2;
        return binary(nums, target, high, low, mid);
    }
}