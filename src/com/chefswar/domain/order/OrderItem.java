
package com.chefswar.domain.order;
import com.chefswar.domain.Customizable;

public class OrderItem {
    private final Customizable dishWithAddOns;
    private final double basePrice;
    private final String dishName;

    public OrderItem(String dishName, double basePrice, Customizable dishWithAddOns) {
        this.dishName = dishName;
        this.basePrice = basePrice;
        this.dishWithAddOns = dishWithAddOns;
    }
    public String getDishName() { return dishName; }
    public double getBasePrice() { return basePrice; }
    public double getFinalItemCost() { return dishWithAddOns.cost(); }
    public String getDescription() { return dishWithAddOns.description(); }
}
