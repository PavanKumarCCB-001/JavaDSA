class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        Map<Integer, Integer> hm = new HashMap<>();

        for (int i = 0; i < nums.length; i++)
            hm.put(nums[i], i);

        for (int i = 0; i < operations.length; i++) {
            if (hm.containsKey(operations[i][0])) {
                int val = hm.get(operations[i][0]);
                nums[val] = operations[i][1];
                hm.remove(operations[i][0]);
                hm.put(operations[i][1], val);
            }
        }
        return nums;
    }
}