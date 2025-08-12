
package com.chefswar.data;

import com.chefswar.domain.*;
import com.chefswar.domain.events.PriceBoard;
import com.chefswar.domain.order.Order;
import com.chefswar.domain.rating.RatingBook;

import java.util.*;

public class DataStore {
    private static final DataStore INSTANCE = new DataStore();
    public static DataStore get() { return INSTANCE; }

    public final Map<String, Restaurant> restaurants = new HashMap<>();
    public final Map<String, Customer> customers = new HashMap<>();
    public final Map<String, Order> orders = new HashMap<>();
    public final RatingBook ratings = new RatingBook();
    public final PriceBoard priceBoard = new PriceBoard();

    private DataStore() {}
}
