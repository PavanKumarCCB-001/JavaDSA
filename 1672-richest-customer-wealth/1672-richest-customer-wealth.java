class Solution {
    public int maximumWealth(int[][] accounts) {
        int mx = Integer.MIN_VALUE;
        for (int[] i : accounts) {
            int s = 0;
            for (int j : i)
                s += j;
            if (s > mx)
                mx = s;
        }
        return mx;
    }
}