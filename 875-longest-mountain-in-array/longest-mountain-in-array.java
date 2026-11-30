class Solution {
    public int longestMountain(int[] arr) {
        int len=0;
        int a=0;
        int b=0;
        for(int i=1;i<arr.length;i++){
            if ((b>0 && arr[i-1]<arr[i]) || arr[i-1]==arr[i]){
                a=0;
                b=0;
            }
            if(arr[i-1]<arr[i]){
                a++;
            } 
            else if(arr[i-1]>arr[i]){
                b++;
            }
            if (a>0 && b>0){
                len=Math.max(len,a+b+1);
            }
        }
    return len; 
    }
}