//    ----BRUTE FORCE SOLUTION----
//Time Complexity: O(n*m), where n is the number of piles and m is the max bananas in a pile
//Space Complexity: O(1) 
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
