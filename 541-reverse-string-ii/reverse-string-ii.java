class Solution {
    public String reverseStr(String s, int k) {
        char[] chars=s.toCharArray();
        int n=chars.length;
        for(int i=0;i<n;i+=2*k){
            int l = i;
            int r = Math.min(i + k - 1, n - 1);
            while (l < r) {
                char temp = chars[l];
                chars[l] = chars[r];
                chars[r] = temp;
                l++;
                r--;
            }
        }
    return new String(chars);
    }
}
