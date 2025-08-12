
package com.chefswar.domain;
public class Dish implements Customizable {
    private final String name;
    private final double basePrice;
    public Dish(String name, double basePrice) {
        this.name = name; this.basePrice = basePrice;
    }
    @Override public String description() { return name; }
    @Override public double cost() { return basePrice; }
}
