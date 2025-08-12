
package com.chefswar.domain.decorators;
import com.chefswar.domain.Customizable;

public class SpicySauce extends AddOnDecorator {
    public SpicySauce(Customizable inner) { super(inner); }
    @Override public String description() { return inner.description() + " + Spicy Sauce"; }
    @Override public double cost() { return inner.cost() + 15.0; }
}
