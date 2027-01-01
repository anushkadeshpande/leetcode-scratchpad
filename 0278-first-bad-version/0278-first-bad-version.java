public class Solution extends VersionControl {

    public int firstBadVersion(int n) {
        return findFirstBadVersion(1, n);
    }

    public int findFirstBadVersion(int start, int end) {

        if (start == end) {
            return start;
        }

        int mid = start + (end - start) / 2;

        if (isBadVersion(mid)) {
            return findFirstBadVersion(start, mid);
        } else {
            return findFirstBadVersion(mid + 1, end);
        }
    }
}