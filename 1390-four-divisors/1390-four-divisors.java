class Solution {
    public int sumFourDivisors(int[] nums) {

        int res = 0;
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int s = 0, c = 0;

            for (int j = 1; j <= Math.sqrt(num); j++) {
                if (num % j == 0) {
                    s += j;
                    c++;
                    if ((num / j) != j) {
                        s += num / j;
                        c++;
                    }
                }
            }
            if (c == 4)
                res += s;
        }
        return res;
    }
}