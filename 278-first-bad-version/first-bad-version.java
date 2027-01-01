/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int start=1;
        int end=n;
        int middle=(start+end)/2;
        while(start<end)
        {
            middle = start+(end-start)/2;
            if(isBadVersion(middle))
                end=middle;
            else
                start=middle+1;
        }
        return start;
    }
}