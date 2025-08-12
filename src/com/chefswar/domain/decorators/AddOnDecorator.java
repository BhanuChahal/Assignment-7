
package com.chefswar.domain.decorators;
import com.chefswar.domain.Customizable;

public abstract class AddOnDecorator implements Customizable {
    protected final Customizable inner;
    protected AddOnDecorator(Customizable inner) { this.inner = inner; }
}
