class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low=1;
        int high=maxi(piles);
        while(low<=high){
            int mid=(low+high)/2;
            long total=f(mid,piles);
            if(total<=h){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return low;
        
    }
    int maxi(int [] piles){
        int m=piles[0];
        for(int a:piles){
            m=Math.max(a,m);
        }
        return m;
    }
    long f(int mid,int[]piles){
        long total=0;
        for(int a:piles){
            total+=(a+mid-1)/mid;
        }
        return total;
    }
}