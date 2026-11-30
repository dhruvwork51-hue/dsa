class Cashier {
    int n, count, discount;
    int[] products;
    int[] prices;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;
        this.products = products;
        this.prices = prices;
    }

    public double getBill(int[] product, int[] amount) {
        count++;
        double total = 0;

        for (int i = 0; i < product.length; i++) {
            for (int j = 0; j < products.length; j++) {
                if (product[i] == products[j]) {
                    total += (double) prices[j] * amount[i];
                    break;
                }
            }
        }

        if (count % n == 0) {
            total = total * (100 - discount) / 100.0;
        }

        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */