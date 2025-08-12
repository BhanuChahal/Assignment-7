
package com.chefswar.services;

import com.chefswar.data.DataStore;
import com.chefswar.domain.Restaurant;
import com.chefswar.domain.order.OrderItem;

import java.util.*;
import java.util.stream.Collectors;

public class AnalyticsService {
    private final DataStore ds = DataStore.get();

    public List<Map.Entry<String, Long>> top3Dishes() {
        Map<String, Long> counts = ds.orders.values().stream()
                .flatMap(o -> o.getItems().stream())
                .collect(Collectors.groupingBy(OrderItem::getDishName, Collectors.counting()));
        return counts.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(3)
                .collect(Collectors.toList());
    }

    public Optional<Restaurant> topRevenueRestaurant() {
        return ds.restaurants.values().stream()
                .max(Comparator.comparing(Restaurant::getRevenue));
    }

    public Optional<Map.Entry<String, Double>> highestRatedDish() {
        Map<String, Double> avg = ds.ratings.averages();
        return avg.entrySet().stream()
                .max(Map.Entry.comparingByValue());
    }
}
