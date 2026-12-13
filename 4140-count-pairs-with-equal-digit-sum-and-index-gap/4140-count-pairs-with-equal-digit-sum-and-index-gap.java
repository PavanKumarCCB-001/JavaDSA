class Solution {
    public long countPairs(int[] nums, int d) {
        if (nums.length == 1)
            return 0;

        long cnt = 0;
        int[] ds = new int[nums.length];

        // Let's find the digit sum of every element in array
        for (int i = 0; i < nums.length; i++) {
            int number = nums[i], s = 0;
            while (number > 0) {
                int ed = number % 10;
                s += ed;
                number /= 10;
            }
            ds[i] = s;
        }

        Map<Integer, Integer> hm = new HashMap<>();
        for (int j = 0; j < nums.length; j++) {
            int i = j - d;
            if (i >= 0)
                hm.put(ds[i], hm.getOrDefault(ds[i], 0) + 1);
            cnt += hm.getOrDefault(ds[j], 0);
        }
        return cnt;
    }
}