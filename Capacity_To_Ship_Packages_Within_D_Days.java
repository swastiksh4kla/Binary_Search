//    ----BRUTE FORCE----
//Time Complexity: O(m*n)  &  Space Complexity: O(1)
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
