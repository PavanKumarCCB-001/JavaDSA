class Solution {
    public int countPrimes(int n) {
        if (n <= 2)
            return 0;

        int cnt = 0, limit = (int)Math.sqrt(n);
        boolean[] arr = new boolean[n];
        Arrays.fill(arr, true);

        for (int i = 2; i <= limit; i++) {
            if (arr[i]) {
                for (int j = i * i; j < n; j = j + i) {
                    if (arr[j])
                        arr[j] = false;
                }
            }
        }
        for (int i = 2; i < n; i++) {
            if (arr[i])
                cnt++;
        }
        return cnt;
    }
}