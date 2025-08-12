
package com.chefswar.domain.decorators;
import com.chefswar.domain.Customizable;

public class DoubleChicken extends AddOnDecorator {
    public DoubleChicken(Customizable inner) { super(inner); }
    @Override public String description() { return inner.description() + " + Double Chicken"; }
    @Override public double cost() { return inner.cost() + 75.0; }
}
