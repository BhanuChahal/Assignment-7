
package com.chefswar.domain.decorators;
import com.chefswar.domain.Customizable;

public class ExtraCheese extends AddOnDecorator {
    public ExtraCheese(Customizable inner) { super(inner); }
    @Override public String description() { return inner.description() + " + Extra Cheese"; }
    @Override public double cost() { return inner.cost() + 30.0; }
}
