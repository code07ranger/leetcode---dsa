class Solution {
    public int[] divisibilityArray(String word, int m) {
        int n=word.length();
        int[] div=new int[n];
        long r=0;
        for(int i=0;i<n;i++){
            int d=word.charAt(i)-'0';
            r=(r*10+d)%m;
            if(r==0){
                div[i]=1;
            }
        }
    return div;  
    }
}