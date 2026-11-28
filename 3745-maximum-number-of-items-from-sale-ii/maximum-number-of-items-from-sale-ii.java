class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int minPrice = Integer.MAX_VALUE;
        int maxFactor = 0;
        int[] freq = new int[n + 1];

        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
            if (item[0] > maxFactor) maxFactor = item[0];
        }

        int[] multipleCount = new int[maxFactor + 1];
        for (int f = 1; f <= maxFactor; f++) {
            if (freq[f] > 0) {
                for (int m = f; m <= maxFactor; m += f) {
                    multipleCount[f] += freq[m];
                }
            }
        }

        java.util.Map<Integer, Long> costCount = new java.util.TreeMap<>();
        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];
            int count = multipleCount[factor] - 1;
            if (count > 0 && price <= 2L * minPrice) {
                costCount.merge(price, (long) count, Long::sum);
            }
        }

        int total = 0;
        for (java.util.Map.Entry<Integer, Long> entry : costCount.entrySet()) {
            int price = entry.getKey();
            long count = entry.getValue();
            if (budget < price) break;
            
            long include = Math.min(count, budget / (long) price);
            total += 2 * include;
            budget -= include * price;
        }
        
        total += budget / minPrice;
        return total;
    }
}   