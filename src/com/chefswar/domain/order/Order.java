
package com.chefswar.domain.order;

import com.chefswar.domain.discount.DiscountStrategy;
import com.chefswar.domain.enums.OrderStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private final String id;
    private final String customerId;
    private final String restaurantId;
    private final LocalDateTime createdAt = LocalDateTime.now();
    private OrderStatus status = OrderStatus.CREATED;
    private final List<OrderItem> items = new ArrayList<>();
    private DiscountStrategy discountStrategy;

    public Order(String id, String customerId, String restaurantId, DiscountStrategy ds) {
        this.id = id; this.customerId = customerId; this.restaurantId = restaurantId; this.discountStrategy = ds;
    }
    public void addItem(OrderItem oi) { items.add(oi); }
    public List<OrderItem> getItems() { return items; }
    public String getId() { return id; }
    public String getCustomerId() { return customerId; }
    public String getRestaurantId() { return restaurantId; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }

    public BillBreakdown bill() {
        double base = items.stream().mapToDouble(OrderItem::getBasePrice).sum();
        double totalWithAddOns = items.stream().mapToDouble(OrderItem::getFinalItemCost).sum();
        double addOnTotal = Math.max(0, totalWithAddOns - base);
        double discounted = discountStrategy.apply(totalWithAddOns);
        double gst = discounted * 0.05;
        double grand = round2(discounted + gst);
        return new BillBreakdown(round2(base), round2(addOnTotal), round2(discounted), round2(gst), grand, discountStrategy.label());
    }
    private double round2(double x) { return Math.round(x*100.0)/100.0; }
}
