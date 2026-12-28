//Time Complexity: O(log n)
//Space Complexity: O(1)
class Solution {
    public int search(int[] nums, int target) {
        int first = 0;
        int last = nums.length-1;

        while(first<=last){
            int mid = first+((last-first)/2);
            if(nums[mid]==target)   return mid;
            if(nums[mid]>=nums[first]){  //if true means, left half is sorted
                if(nums[first]<=target && target<nums[mid]) last = mid-1;  
                else    first = mid+1;
            }
            else if(nums[mid]<=nums[last]){  //if true means, right half is sorted
                if(nums[mid]<target && target<=nums[last])  first = mid+1;
                else    last = mid-1;
            }
        }
        return -1;
    }
}
