
package com.chefswar;

import com.chefswar.data.DataStore;
import com.chefswar.domain.*;
import com.chefswar.domain.decorators.DoubleChicken;
import com.chefswar.domain.decorators.ExtraCheese;
import com.chefswar.domain.decorators.SpicySauce;
import com.chefswar.domain.discount.*;
import com.chefswar.domain.order.*;
import com.chefswar.services.*;

import java.util.*;
import java.util.stream.Collectors;

public class App {
    public static void main(String[] args) {
        DataStore ds = DataStore.get();
        RestaurantService rs = new RestaurantService();
        OrderService os = new OrderService();
        AdminService admin = new AdminService();
        AnalyticsService analytics = new AnalyticsService();

        // Seed users
        Customer c1 = new Customer("C1", "Bhanu");
        ds.customers.put(c1.getId(), c1);

        // Seed restaurants
        Restaurant r1 = new Restaurant("R1", "Hot & Fast");
        Restaurant r2 = new Restaurant("R2", "Spice Hub");
        Restaurant r3 = new Restaurant("R3", "Grill House");

        // Menus (>=5 dishes to avoid auto-block)
        Arrays.asList(r1, r2, r3).forEach(r -> {
            r.addDish("Margherita Pizza", 299);
            r.addDish("Chicken Burger", 199);
            r.addDish("Paneer Tikka", 249);
            r.addDish("Veg Biryani", 229);
            r.addDish("Chicken Biryani", 279);
        });

        // Register (Observer subscriptions to PriceBoard)
        rs.register(r1);
        rs.register(r2);
        rs.register(r3);

        // SHOW PRICE WAR: r1 drops a dish price by >15% => others drop 5% if they have it
        System.out.println("\n== Price War Demo ==");
        r1.changePrice("Chicken Biryani", 229, ds.priceBoard); // from 279 -> 229 (~17.9% drop)
        System.out.println("R1 price now: " + r1.find("Chicken Biryani").get().getPrice());
        System.out.println("R2 price now: " + r2.find("Chicken Biryani").get().getPrice());
        System.out.println("R3 price now: " + r3.find("Chicken Biryani").get().getPrice());

        // Customer places an order at R2 with add-ons (Decorator)
        System.out.println("\n== Place Order Demo ==");
        DiscountStrategy ds1 = new PercentageDiscount(10); // Strategy in action
        Order order = new Order("O1", c1.getId(), r2.getId(), ds1);

        // Base price from menu (important for bill breakdown)
        double baseCB = r2.find("Chicken Burger").get().getPrice();
        Customizable burger = new Dish("Chicken Burger", baseCB);
        burger = new DoubleChicken(burger);
        burger = new SpicySauce(burger);

        order.addItem(new OrderItem("Chicken Burger", baseCB, burger));

        double baseMB = r2.find("Margherita Pizza").get().getPrice();
        Customizable pizza = new Dish("Margherita Pizza", baseMB);
        pizza = new ExtraCheese(pizza);
        order.addItem(new OrderItem("Margherita Pizza", baseMB, pizza));

        // Save + print bill
        os.save(order);
        BillBreakdown bill = order.bill();
        printBill(order, bill);

        // Ratings
        ds.ratings.rate("Chicken Burger", 5);
        ds.ratings.rate("Chicken Burger", 4);
        ds.ratings.rate("Margherita Pizza", 3);

        // Order history
        System.out.println("\n== Order History for " + c1.getName() + " ==");
        os.ordersByCustomer(c1.getId()).forEach(o ->
            System.out.println(o.getId() + " at " + o.getCreatedAt() + " items=" +
                o.getItems().stream().map(OrderItem::getDishName).collect(Collectors.joining(", "))
            )
        );

        // Admin analytics
        System.out.println("\n== Analytics ==");
        System.out.println("Top 3 dishes: " + analytics.top3Dishes());
        analytics.topRevenueRestaurant().ifPresent(top ->
                System.out.println("Top revenue restaurant: " + top.getName() + " (₹" + top.getRevenue() + ")"));
        analytics.highestRatedDish().ifPresent(e ->
                System.out.println("Highest avg rated dish: " + e.getKey() + " (" + String.format("%.2f", e.getValue()) + "★)")
        );

        // Auto-block demo: drop r3 below 5 dishes
        r3.removeDish("Veg Biryani");
        r3.removeDish("Paneer Tikka");
        r3.removeDish("Margherita Pizza");
        r3.removeDish("Chicken Burger");
        System.out.println("\nR3 blocked? " + r3.isBlocked() + " (menu size=" + r3.getMenu().size() + ")");

        // Try starting another price war from blocked R3 (no effect)
        try {
            r3.changePrice("Chicken Biryani", 199, ds.priceBoard);
        } catch (Exception ignored) {}
    }

    private static void printBill(Order order, BillBreakdown b) {
        System.out.println("------ BILL (" + order.getId() + ") ------");
        for (OrderItem it : order.getItems()) {
            System.out.printf("%s  Base: ₹%.2f  Customized: %s  Final: ₹%.2f%n",
                    it.getDishName(), it.getBasePrice(), it.getDescription(), it.getFinalItemCost());
        }
        System.out.printf("Base Total: ₹%.2f%n", b.baseTotal);
        System.out.printf("Add-ons:    ₹%.2f%n", b.addOnTotal);
        System.out.println("Discount:   " + b.discountLabel);
        System.out.printf("Subtotal:   ₹%.2f%n", b.discountedSubtotal);
        System.out.printf("GST (5%%):   ₹%.2f%n", b.gst);
        System.out.printf("Grand Total:₹%.2f%n", b.grandTotal);
        System.out.println("--------------------------");
    }
}
