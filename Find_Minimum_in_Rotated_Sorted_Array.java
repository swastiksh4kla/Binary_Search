//Time Complexity: O(log n)
//Space Complexity: O(n)
class Solution {
    public int findMin(int[] nums) {
        int first = 0;
        int last = nums.length-1;
        int min = Integer.MAX_VALUE;

        while(first<=last){
            int mid = first+((last-first)/2);
            if(nums[first]<=nums[mid]){   //left half is sorted
                min=Math.min(min,nums[first]);
                first = mid+1;
            }
            else if(nums[mid]<=nums[last]){ //right half is sorted
                min=Math.min(min,nums[mid]);
                last = mid-1;
            }
        }
        return min;
    }
}
