import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        // 1. Count how many item types have each factor
        int[] freq = new int[n + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        // 2. Count items whose factor is divisible by each factor f
        int[] multiples = new int[n + 1];

        for (int f = 1; f <= n; f++) {
            for (int m = f; m <= n; m += f) {
                multiples[f] += freq[m];
            }
        }

        // 3. Find the cheapest item price
        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            minPrice = Math.min(minPrice, item[1]);
        }

        // 4. Collect useful double-value purchases
        List<int[]> options = new ArrayList<>();

        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];

            int gain = multiples[factor] - 1;

            // Only consider purchases that give 2 items
            // and are cheaper than buying 2 normal items
            if (gain > 0 && price < 2L * minPrice) {
                options.add(new int[]{price, gain});
            }
        }

        // 5. Buy cheaper double-value copies first
        options.sort((a, b) -> Integer.compare(a[0], b[0]));

        long result = 0;
        long remainingBudget = budget;

        for (int[] option : options) {
            long price = option[0];
            long gain = option[1];

            // How many copies can we buy?
            long count = Math.min(gain, remainingBudget / price);

            // Each copy gives 2 items
            result += 2 * count;
            remainingBudget -= count * price;
        }

        // 6. Spend the remaining money on the cheapest normal item
        result += remainingBudget / minPrice;

        return (int) result;
    }
}