class Solution {
    public int secondHighest(String s) {
        int l = Integer.MIN_VALUE, sl = Integer.MIN_VALUE;

        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                int num = ch - '0';
                if (num > l) {
                    sl = l;
                    l = num;
                } else if (num > sl && num != l)
                    sl = num;
            }
        }
        return sl == Integer.MIN_VALUE ? -1 : sl;
    }
}