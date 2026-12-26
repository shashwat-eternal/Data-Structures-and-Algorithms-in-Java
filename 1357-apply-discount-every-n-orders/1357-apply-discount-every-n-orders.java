class Cashier {
    private int n;
    private int discount;
    private int count;
    private Map<Integer, Integer> priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;
        this.priceMap = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        double total = 0;

        for (int i = 0; i < product.length; i++) {
            total += (double) priceMap.get(product[i]) * amount[i];
        }

        count++;

        if (count % n == 0) {
            total *= (100.0 - discount) / 100.0;
        }

        return total;
    }
}