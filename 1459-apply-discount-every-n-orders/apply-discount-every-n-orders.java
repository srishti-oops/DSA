import java.util.HashMap;
import java.util.Map;

class Cashier {
    private int n;
    private int discount;
    private int count = 0;
    private Map<Integer, Integer> productToPrice = new HashMap<>();

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++) {
            productToPrice.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        count++;
        double total = 0;
        for (int i = 0; i < product.length; i++) {
            total += productToPrice.get(product[i]) * amount[i];
        }
        
        if (count % n == 0) {
            total *= (1.0 - (double) discount / 100.0);
        }
        
        return total;
    }
}