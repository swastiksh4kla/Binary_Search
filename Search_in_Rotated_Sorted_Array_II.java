//Time Complexity: O(log n) (O(n) for worst case due to duplicates)
//Space Complexity: O(1)
class Solution {
    public boolean search(int[] nums, int target) {
        int first = 0;
        int last = nums.length-1;

        while(first<=last){
            int mid = first+((last-first)/2);
            if(nums[mid]==target)   return true;
            //shrink if first, mid and last all have the same elements
            if(nums[first]==nums[mid] && nums[last]==nums[mid]){
                first++;
                last--;
                continue;
            }
            if(nums[first]<=nums[mid]){  //means left half is sorted
                if(nums[first]<=target && target<nums[mid]) last=mid-1;
                else    first=mid+1;
            }
            else if(nums[last]>=nums[mid]){ //means right half is sorted
                if(nums[mid]<target && target<=nums[last])   first=mid+1;
                else    last=mid-1;
            }
        }
        return false;
    }
}
