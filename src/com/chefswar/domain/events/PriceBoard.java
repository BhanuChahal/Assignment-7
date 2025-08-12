
package com.chefswar.domain.events;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class PriceBoard {
    private final List<Consumer<PriceDropEvent>> listeners = new ArrayList<>();
    public void subscribe(Consumer<PriceDropEvent> listener) { listeners.add(listener); }
    public void unsubscribe(Consumer<PriceDropEvent> listener) { listeners.remove(listener); }

    public void publish(PriceDropEvent event) {
        listeners.forEach(l -> l.accept(event));
    }
}
