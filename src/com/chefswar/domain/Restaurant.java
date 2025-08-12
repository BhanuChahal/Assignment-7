
package com.chefswar.domain;

import com.chefswar.domain.events.PriceBoard;
import com.chefswar.domain.events.PriceDropEvent;

import java.util.*;
import java.util.function.Consumer;

public class Restaurant {
    private final String id;
    private final String name;
    private boolean blocked = false;
    private final Map<String, MenuItem> menu = new HashMap<>();
    private double revenue = 0.0;
    private final List<Consumer<PriceDropEvent>> subscriptions = new ArrayList<>();

    public Restaurant(String id, String name) { this.id = id; this.name = name; }
    public String getId() { return id; }
    public String getName() { return name; }
    public boolean isBlocked() { return blocked || menu.size() < 5; }
    public double getRevenue() { return revenue; }
    public void addRevenue(double amount) { revenue += amount; }
    public Collection<MenuItem> getMenu() { return Collections.unmodifiableCollection(menu.values()); }
    public Optional<MenuItem> find(String dishName) { return Optional.ofNullable(menu.get(dishName)); }

    public void addDish(String dishName, double price) {
        menu.put(dishName, new MenuItem(dishName, price));
    }
    public void removeDish(String dishName) { menu.remove(dishName); }

    public void connectTo(PriceBoard board) {
        Consumer<PriceDropEvent> listener = evt -> {
            if (!this.isBlocked()
                    && !this.id.equals(evt.restaurantId)
                    && this.menu.containsKey(evt.dishName)
                    && evt.dropPercent() > 15.0) {
                MenuItem myItem = this.menu.get(evt.dishName);
                double newPrice = myItem.getPrice() - (myItem.getPrice() * 0.05);
                myItem.setPrice(round2(newPrice));
                System.out.println("[Price War] " + name + " adjusted " + evt.dishName + " to ₹" + myItem.getPrice());
            }
        };
        subscriptions.add(listener);
        board.subscribe(listener);
    }

    public void disconnectFrom(PriceBoard board) {
        subscriptions.forEach(board::unsubscribe);
        subscriptions.clear();
    }

    public void changePrice(String dishName, double newPrice, PriceBoard board) {
        MenuItem item = menu.get(dishName);
        if (item == null) throw new IllegalArgumentException("Dish not in menu");
        double old = item.getPrice();
        item.setPrice(round2(newPrice));
        board.publish(new PriceDropEvent(this.id, dishName, old, newPrice));
    }

    private double round2(double x) { return Math.round(x * 100.0) / 100.0; }
}
