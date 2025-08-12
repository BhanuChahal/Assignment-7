
package com.chefswar.domain.discount;
public class NoDiscount implements DiscountStrategy {
    @Override public double apply(double subtotal) { return subtotal; }
    @Override public String label() { return "No Discount"; }
}
