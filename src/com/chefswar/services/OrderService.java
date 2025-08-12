
package com.chefswar.services;

import com.chefswar.data.DataStore;
import com.chefswar.domain.order.BillBreakdown;
import com.chefswar.domain.order.Order;

import java.util.*;
import java.util.stream.Collectors;

public class OrderService {
    private final DataStore ds = DataStore.get();

    public void save(Order order) {
        ds.orders.put(order.getId(), order);
        BillBreakdown bill = order.bill();
        ds.restaurants.get(order.getRestaurantId()).addRevenue(bill.grandTotal);
    }

    public List<Order> ordersByCustomer(String customerId) {
        return ds.orders.values().stream()
                .filter(o -> o.getCustomerId().equals(customerId))
                .sorted(Comparator.comparing(Order::getCreatedAt).reversed())
                .collect(Collectors.toList());
    }
}
