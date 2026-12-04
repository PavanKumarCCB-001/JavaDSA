class Solution {
    public int firstMatchingIndex(String s) {
        int i = 0, j = s.length() - 1, res = -1;
        while (i < s.length()) {
            if (s.charAt(i) == s.charAt(j)) {
                res = i;
                break;
            }
            i++;
            j--;
        }
        return res;
    }
}