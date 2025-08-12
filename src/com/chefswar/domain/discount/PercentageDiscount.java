
package com.chefswar.domain.discount;
public class PercentageDiscount implements DiscountStrategy {
    private final double percent; // e.g., 10 for 10%
    public PercentageDiscount(double percent) { this.percent = percent; }
    @Override public double apply(double subtotal) { return subtotal * (1 - percent/100.0); }
    @Override public String label() { return String.format("%.0f%% Off", percent); }
}
