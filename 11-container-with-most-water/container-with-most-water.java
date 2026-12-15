class Solution {
    public int maxArea(int[] arr) {
        int i=0;
        int j=arr.length -1;
        int maxarea=0;
        while(i<j){
            int area=Math.min(arr[i],arr[j])*(j-i);
            maxarea=Math.max(maxarea,area);
            if(arr[i]<arr[j]){
                i++;
            }
            else{
                j--;
            }
           
        }

        return maxarea;
    }
}