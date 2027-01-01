//    ----BRUTE FORCE SOLUTION----
//Time Complexity: O(n*m), where n is the number of piles and m is the max bananas in a pile
//Space Complexity: O(1) 
/*
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxSpeed = 0;
        for(int i=0;i<piles.length;i++){
            maxSpeed = Math.max(maxSpeed,piles[i]);
        }
        for(int i=1;i<=maxSpeed;i++){
            long currHr=0;
            for(int j=0;j<piles.length;j++){
                currHr= currHr+(long)Math.ceil((double)piles[j]/i);
            }
            if(currHr<=h)  return i;
        }
        return maxSpeed;
    }
}
*/



//    ----OPTIMIZED SOLUTION----
//Time Complexity: O(n*log m), where n is the number of piles and m is the max. number of bananas in a single pile
//Space Complexity: O(1)
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxSpeed = 0;
        for(int i=0;i<piles.length;i++){
            maxSpeed = Math.max(maxSpeed,piles[i]);
        }
        
        int minSpeed = maxSpeed;
        int first = 1;
        int last = maxSpeed;
        while(first <= last){
            int mid = first+((last-first)/2);
            long currHr = 0;
            for(int i=0;i<piles.length;i++){
                currHr = currHr+(long)Math.ceil((double)piles[i]/mid);
            }
            if(currHr <= h){
                minSpeed = Math.min(minSpeed,mid);
                last = mid-1;
            }
            else if(currHr>h)   first = mid+1;
        }
        return minSpeed;
    }
}
