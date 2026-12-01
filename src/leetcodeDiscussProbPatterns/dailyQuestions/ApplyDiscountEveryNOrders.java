package leetcodeDiscussProbPatterns.dailyQuestions;

import java.util.HashMap;
import java.util.Map;

public class ApplyDiscountEveryNOrders {
    public static void main(String[] args) {
        Cashier cashier = new Cashier(
                3,
                50,
                new int[]{1, 2, 3, 4, 5, 6, 7},
                new int[]{100, 200, 300, 400, 300, 200, 100}
        );

        System.out.println(cashier.getBill(new int[]{1, 2}, new int[]{1, 2}));                        // 500.0 (1st customer, no discount)
        System.out.println(cashier.getBill(new int[]{3, 7}, new int[]{10, 10}));                      // 4000.0 (2nd customer, no discount)
        System.out.println(cashier.getBill(new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{1, 1, 1, 1, 1, 1, 1})); // 800.0 (3rd customer, 50% discount)
        System.out.println(cashier.getBill(new int[]{4}, new int[]{10}));                             // 4000.0 (4th customer, no discount)
        System.out.println(cashier.getBill(new int[]{7, 3}, new int[]{10, 10}));                      // 4000.0 (5th customer, no discount)
        System.out.println(cashier.getBill(new int[]{7, 5, 3, 1, 6, 4, 2}, new int[]{10, 10, 10, 9, 9, 9, 7})); // 7350.0 (6th customer, 50% discount)
        System.out.println(cashier.getBill(new int[]{2, 3, 5}, new int[]{5, 3, 2}));                    // 2500.0 (7th customer, no discount)
    }

    // Simulation

    /// Let P be the number of products (the length of products and prices), and M be the number of items in a customer's order (the length of product and amount).
    ///
    /// Time complexity: O(P) for initialization; O(M) per getBill() call.
    ///
    /// Initializing the Cashier class involves inserting P product-price pairs into a hash map, which takes O(P) time on average. Each call to getBill() iterates over M items, performing O(1) average-time hash map lookups and arithmetic operations, taking O(M) time in total.
    ///
    /// Space complexity: O(P) for initialization; O(1) auxiliary space per getBill() call.
    ///
    /// The hash map stores P key-value pairs representing the product prices, consuming O(P) auxiliary space. Each call to getBill() uses only O(1) additional space for loop counters and running totals.
    private static class Cashier {

        private final Map<Integer, Integer> price;
        private final int n;
        private final int discount;
        private int customId;

        public Cashier(int n, int discount, int[] products, int[] prices) {
            this.n = n;
            this.discount = discount;
            this.customId = 0;
            this.price = new HashMap<>();

            for (int i = 0; i < products.length; i++) {
                price.put(products[i], prices[i]);
            }
        }

        public double getBill(int[] product, int[] amount) {
            customId++;
            double payment = 0.0;

            for (int i = 0; i < product.length; i++) {
                payment += price.get(product[i]) * amount[i];
            }

            if (customId % n == 0) {
                payment -= (payment * discount) / 100.0;
            }

            return payment;
        }
    }

    /**
     * Your Cashier object will be instantiated and called as such:
     * Cashier obj = new Cashier(n, discount, products, prices);
     * double param_1 = obj.getBill(product,amount);
     */
}

