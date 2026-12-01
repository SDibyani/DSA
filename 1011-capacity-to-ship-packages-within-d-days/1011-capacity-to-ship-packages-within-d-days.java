class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low= getMax(weights);
        int high = getSum(weights);
     
     while(low < high) {
        int mid = low + (high-low) /2 ;
        if(canShip(weights,days,mid)){
            high = mid;
        } else {
            low= mid+1;
        }
     }
     return low;

    }
    public int getMax(int [] weights){
        int max=0; 
        for(int w: weights){
            max= Math.max(max,w);
        }
        return max;
    }

    public int getSum(int [] weights){
        int sum=0;
        for(int w:weights){
            sum +=w;
        }
        return sum ;
    }

    public boolean canShip(int [] weights, int days,int capacity){
        int dayCount=1; 
        int currentLoad=0;
        for(int w:weights){
            if(currentLoad + w > capacity){
                dayCount++;
                currentLoad=0;
            }
            currentLoad +=w;
            if(dayCount > days) return false;
        }
        return true;

    }
}