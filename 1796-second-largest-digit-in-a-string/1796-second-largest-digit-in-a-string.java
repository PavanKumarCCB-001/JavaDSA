class Solution {
    public int secondHighest(String s) {

        // 1. Adding Unique Digits from String into Set
        Set<Character> SS = new HashSet<>(); // Declaration
        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) // Checks if it is digit
                SS.add(s.charAt(i));
        }

        if(SS.size() == 0)  // If Given String Doesn't have any Digits
            return -1;

        // 2. Added Numbers into int[]
        int[] arr = new int[SS.size()]; // Declaring Array of Set Size
        int idx = 0;
        for (Character x : SS)
            arr[idx++] = Character.getNumericValue(x); // Adding into Array

        // 3. Let's find the Second Largest Number
        int l = arr[0], sl = -1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > l) {
                sl = l;
                l = arr[i];
            } else if (arr[i] > sl && arr[i] != l)
                sl = arr[i];
        }
        return sl == -1 ? -1 : sl;
    }
}