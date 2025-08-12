
package com.chefswar.services;

import com.chefswar.data.DataStore;
import com.chefswar.domain.Restaurant;

import java.util.Collection;
import java.util.Optional;

public class RestaurantService {
    private final DataStore ds = DataStore.get();

    public void register(Restaurant r) {
        ds.restaurants.put(r.getId(), r);
        r.connectTo(ds.priceBoard);
    }

    public Optional<Restaurant> byId(String id) { return Optional.ofNullable(ds.restaurants.get(id)); }
    public Collection<Restaurant> all() { return ds.restaurants.values(); }
}
