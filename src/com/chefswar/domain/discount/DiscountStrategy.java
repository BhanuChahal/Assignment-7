
package com.chefswar.domain.discount;
public interface DiscountStrategy {
    double apply(double subtotal);
    String label();
}
