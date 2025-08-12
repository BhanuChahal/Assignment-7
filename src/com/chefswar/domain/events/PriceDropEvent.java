
package com.chefswar.domain.events;
public class PriceDropEvent {
    public final String restaurantId;
    public final String dishName;
    public final double oldPrice;
    public final double newPrice;
    public PriceDropEvent(String restaurantId, String dishName, double oldPrice, double newPrice) {
        this.restaurantId = restaurantId; this.dishName = dishName;
        this.oldPrice = oldPrice; this.newPrice = newPrice;
    }
    public double dropPercent() {
        return oldPrice <= 0 ? 0 : (oldPrice - newPrice) * 100.0 / oldPrice;
    }
}
