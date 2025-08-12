
package com.chefswar.domain.discount;
public class ThresholdDiscount implements DiscountStrategy {
    private final double threshold, off;
    public ThresholdDiscount(double threshold, double off) {
        this.threshold = threshold; this.off = off;
    }
    @Override public double apply(double subtotal) {
        return subtotal >= threshold ? Math.max(0, subtotal - off) : subtotal;
    }
    @Override public String label() { return String.format("₹%.0f off over ₹%.0f", off, threshold); }
}
