
package com.chefswar.services;

import com.chefswar.data.DataStore;
import com.chefswar.domain.Restaurant;

public class AdminService {
    private final DataStore ds = DataStore.get();

    public void block(String restaurantId) {
        Restaurant r = ds.restaurants.get(restaurantId);
        if (r == null) return;
        r.disconnectFrom(ds.priceBoard);
    }
    public void unblock(String restaurantId) {
        Restaurant r = ds.restaurants.get(restaurantId);
        if (r == null) return;
        r.connectTo(ds.priceBoard);
    }
}
