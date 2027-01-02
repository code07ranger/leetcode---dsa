import java.util.HashSet;
import java.util.Set;

class Solution {
    public int secondHighest(String s) {
        Set<Integer> d = new HashSet<>();
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                d.add(c - '0');
            }
        }
        int max = -1;
        int smax = -1;
        for (int num : d) {
            if (num > max) {
                smax = max;
                max = num;
            } else if (num > smax && num < max) {
                smax = num;
            }
        }
    return smax;
    }
}