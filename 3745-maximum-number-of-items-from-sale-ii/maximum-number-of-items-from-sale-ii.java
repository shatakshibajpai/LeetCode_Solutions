class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length, max = n;
        int[] freq = new int[max + 1];
        Arrays.sort(items, (a, b) -> a[1] - b[1]);
        for (int[] x : items) freq[x[0]]++;
        for (int i = 1; i <= max; i++) {
            for (int j = i; j <= max; j += i) {
                if (j != i) freq[i] += freq[j];
            }
        }
        long ans = 0;
        int min = items[0][1];
        long rem = budget;
        for (int[] x : items) {
            int factor = x[0], price = x[1];
            if (price >= 2L * min) break;
            long take = Math.min(freq[factor] - 1, rem / price);
            ans += 2 * take;
            rem -= take * price;
        }
        ans += rem / min;
        return (int) ans;
    }
}