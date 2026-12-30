//Time Complexity: O(log m*n)
//Space Complexity: O(1)
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        if(matrix==null || matrix.length==0 || matrix[0].length==0) return false;
        int rows = matrix.length;
        int cols = matrix[0].length;
        int first = 0;
        int last = rows*cols-1;

        while(first<=last){
            int mid = first+((last-first)/2);
            int midVal = matrix[mid/cols][mid%cols];
            if(midVal==target)  return true;
            else if(midVal>target)  last=mid-1;
            else    first=mid+1;
        }
        return false;
    }
}
