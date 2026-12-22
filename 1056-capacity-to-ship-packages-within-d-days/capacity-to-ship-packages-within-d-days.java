class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low=0;
        int high=0;
        for(int i=0;i<weights.length;i++){
            low=Math.max(low,weights[i]);
            high=high+weights[i];
        }
        while(low<=high){
            int mid=(low+high)/2;
            int d=f(mid,weights);
            if(d<=days){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return low;
        
    }
    int f(int mid,int [] weights){
        int load=0;
        int days=1;
        for(int wt:weights){
            if(load+wt<=mid){
                load=load+wt;
            }
            else{
                days++;
                load=wt;
            }
        }
        return days;
    }
}