/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l = 1, h = n;
        while (l <= h) { // 1<=5; 4<=5; 
            int mid = l + (h - l) / 2; // 3; 4
            if (isBadVersion(mid))
                h = mid - 1; // 3; -> This is the Last Good Version.
            else
                l = mid + 1; // 4
        }
        return l; //4 ; Now it has the First Bad Version
    }
}