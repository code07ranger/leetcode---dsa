import java.util.HashSet;
import java.util.Set;

class Solution {
    public int secondHighest(String s) {
        Set<Integer> digits = new HashSet<>();
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                digits.add(c - '0');
            }
        }
        int max = -1;
        int secondMax = -1;
        for (int num : digits) {
            if (num > max) {
                secondMax = max;
                max = num;
            } else if (num > secondMax && num < max) {
                secondMax = num;
            }
        }
        return secondMax;
    }
}
