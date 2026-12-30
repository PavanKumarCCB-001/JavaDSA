class Solution {
    public String kthDistinct(String[] arr, int k) {
        
        // 1. Traversing through String array, Distinct means Occurs only ONCE.
        Map<String,Integer> hm = new HashMap<>();
        for(String i : arr)
            hm.put(i,hm.getOrDefault(i,0)+1);
        
        // 2. Traversing again through Array, to find Kth Distinct String.
        for(String i : arr){
            int val = hm.get(i);
            if(val == 1)
                k--;
            if(k == 0)
                return i;
        }
        return "";
    }
}