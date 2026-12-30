class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        int c = 0;
        for (int i = 0; i < n; i++) {
            boolean found = true;
            for (int j = 0; j < n; j++) {
                if (i != j && arr[i].equals(arr[j])) {
                    found = false;
                    break;
                }
            }
            if (found) {
                c++;
                if (c == k) {
                    return arr[i];
                }
            }
        }
        return "";
    }
}