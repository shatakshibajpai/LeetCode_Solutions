
import java.util.*;

class Solution {
    public int sumSubarrayMins(int[] arr) {

        int n = arr.length;
        int mod = 1000000007;

        Stack<Integer> st = new Stack<>();
        long ans = 0;

        for (int i = 0; i <= n; i++) {

            while (!st.isEmpty() &&
                   (i == n || arr[st.peek()] >= arr[i])) {

                int mid = st.pop();

                int left = st.isEmpty() ? -1 : st.peek();

                long leftCount = mid - left;
                long rightCount = i - mid;
                ans = (ans + arr[mid] * leftCount
                      * rightCount) % mod;
            }
            st.push(i);
        }
        return (int) ans;
    }
}
