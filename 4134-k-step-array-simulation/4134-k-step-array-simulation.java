class Solution {
    public int[] simulateArray(int[] nums, int k) {
        
        int[] updated = new int[nums.length];  // Length of UPDATED is same as nums
        for(int i = 0; i< nums.length; i++)    // UPDATED is copy of nums.
                updated[i] = nums[i];

        while(k > 0){
            for(int i = 0; i < updated.length;i++) {
                int change = 0;
                
                if(i > 0 && (nums[i] > nums[i-1]))
                    change++;
                if(i<updated.length - 1 && (nums[i] <= nums[i+1]))
                    change--;
                updated[i] += change;
                
            }
            for(int i = 0; i < nums.length; i++) 
                nums[i] = updated[i];
            k--;
        }
        return updated;
    }
}