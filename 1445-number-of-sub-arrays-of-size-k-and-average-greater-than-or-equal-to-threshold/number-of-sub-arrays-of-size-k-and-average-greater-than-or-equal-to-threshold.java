class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int n=arr.length;
        int cnt=0;
        int sum=0;
        int target=threshold*k;
        for(int i=0;i<k;i++){
            sum=sum+arr[i];
        }
        if(sum>=target){
            cnt++;
        }
        for(int i=k;i<n;i++){
            sum=sum-arr[i-k]+arr[i];
            if(sum>=target){
            cnt++;
        }}
        return cnt;
    
}}