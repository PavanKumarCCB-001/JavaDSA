class Solution {
    public boolean checkPerfectNumber(int num) {
        int s = 0;

        for (int i = 1; i < Math.ceil(Math.sqrt(num)); i++) {
            if (num % i == 0) {
                s += i;
                if ((num / i) < num)
                    s += (num / i);
            }
        }
        return s == num;
    }
}