class Solution {
    public int minimizeSet(int divisor1, int divisor2, int uniqueCnt1, int uniqueCnt2) {
        long lcm = (long) divisor1 / gcd(divisor1, divisor2) * divisor2;

        long left = 1, right = 2000000000L;

        while (left < right) {
            long mid = left + (right - left) / 2;

            long a = mid - mid / divisor1;
            long b = mid - mid / divisor2;
            long c = mid - mid / lcm;

            if (a >= uniqueCnt1 && b >= uniqueCnt2 &&
                c >= (long) uniqueCnt1 + uniqueCnt2) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return (int) left;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}