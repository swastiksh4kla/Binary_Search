//                   ----BRUTE FORCE----
// Time Complexity: O(m*n)    &    Space Complexity: O(1)
/*
class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int dayUsed=0;
        int currCap = 1;
        int i=0;
        while(i<weights.length){
            int currWeight = 0;
            while(i<weights.length && currWeight+weights[i]<=currCap){
                currWeight = currWeight + weights[i];
                i++;
            }
            dayUsed++;
            if(dayUsed>days){
                currCap++;
                dayUsed=0;
                i=0;
            }
        }
        return currCap;
    }
}
*/


//                   ----OPTIMIZED SOLUTION----
// Time Complexity: O(m log n)    &    Space Complexity: O(1)
class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int maxCap=0;
        int first=0;
        int last=0;
        for(int i=0;i<weights.length;i++){
            maxCap = Math.max(maxCap,weights[i]);
            last += weights[i];
        }
        first = maxCap;

        int getWeight = last;
        while(first<=last){
            int mid = first+((last-first)/2);
            int daysUsed = 1;
            int currWeight=0;
            for(int i=0;i<weights.length;i++){
                currWeight += weights[i];
                if(currWeight>mid){
                    currWeight = weights[i];
                    daysUsed++;
                }
            }
            if(daysUsed>days)   first = mid+1;
            else{
                last = mid-1;
                getWeight = Math.min(getWeight,mid);
            }
        }
        return getWeight;
    }
}
