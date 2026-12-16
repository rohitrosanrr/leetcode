class Solution {
    public int maxVowels(String s, int k) {
        int cnt=0;
        int n=s.length();
        for(int i=0;i<k;i++){
            char ch=s.charAt(i);
            if(isvowel(ch)){
                cnt++;
            }}
            int max=cnt;
            for(int i=k;i<n;i++){
                char ch=s.charAt(i);
                if(isvowel(ch)){
                    cnt++;

                }
                if(isvowel(s.charAt(i-k))){
                    cnt--;
                }
                max=Math.max(max,cnt);
            }
            return max; 
        }
      
          
    
      public boolean isvowel(char ch){
            return (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u');
        }
}
