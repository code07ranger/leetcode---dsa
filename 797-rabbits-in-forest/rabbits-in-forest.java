class Solution {
    public int numRabbits(int[] answers) {
        int ans=0;
        int[] c=new int[1000];
        for (int a:answers) {
            if(c[a]%(a+1)==0){
                ans+=a+1;
            }
           c[a]++;
        }
        return ans;
    }
}