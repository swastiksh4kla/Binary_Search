//Time complexity: O(log n)
//Space Complexity: O(1)
class Solution {
    public int[] searchRange(int[] nums, int target) {
        int start = getStart(nums,target);
        int end = getEnd(nums,target);
        return new int[]{start,end};
    }

    int getStart(int[] nums, int target){   // to get the starting index of target
        int first = 0;
        int last = nums.length-1;
        int idx = -1;

        while(first<=last){
            int mid = first+((last-first)/2);
            if(nums[mid]==target){
                idx = mid;
                last=mid-1;
            }
            else if(nums[mid]>target)   last = mid-1;
            else    first = mid+1;
        }
        return idx;
    }

    int getEnd(int[] nums, int target){    // to get the last index of target
        int first = 0;
        int last = nums.length-1;
        int idx = -1;

        while(first<=last){
            int mid = first+((last-first)/2);
            if(nums[mid]==target){
                idx = mid;
                first=mid+1;
            }
            else if(nums[mid]>target)   last = mid-1;
            else    first = mid+1;
        }
        return idx;
    }
}
