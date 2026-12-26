class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] freq = new int[n + 1];

        long minPrice = Long.MAX_VALUE;

        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        int[] gain = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j += i) {
                gain[i] += freq[j];
            }
            gain[i]--;
        }

        java.util.Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        long remaining = budget;
        long answer = 0;

        for (int[] item : items) {
            long price = item[1];

            if (price >= 2 * minPrice) {
                break;
            }

            long count = gain[item[0]];

            if (count <= 0) {
                continue;
            }

            long buy = Math.min(count, remaining / price);

            remaining -= buy * price;
            answer += 2 * buy;
        }

        answer += remaining / minPrice;

        return (int) answer;
    }
}