class Solution {
    public int largestInteger(int num) {
        char[] d=String.valueOf(num).toCharArray();
        int n=d.length;
        for(int i=0;i<n;i++){
            int maxidx=i;
            for(int j=i+1;j<n;j++){
                if((d[i]-'0')%2==(d[j]-'0')%2){
                    if(d[j]>d[maxidx]){
                        maxidx=j;
                    }
                }
            }
            char temp=d[i];
            d[i]=d[maxidx];
            d[maxidx]=temp;
        }
    return Integer.parseInt(new String(d));
    }
}