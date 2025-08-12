
package com.chefswar.domain.rating;
import java.util.*;

public class RatingBook {
    private final Map<String, List<Integer>> map = new HashMap<>();

    public void rate(String dishName, int stars) {
        if (stars < 1 || stars > 5) throw new IllegalArgumentException("Stars 1-5");
        map.computeIfAbsent(dishName, k -> new ArrayList<>()).add(stars);
    }
    public OptionalDouble average(String dishName) {
        List<Integer> r = map.get(dishName);
        if (r == null || r.isEmpty()) return OptionalDouble.empty();
        return OptionalDouble.of(r.stream().mapToInt(i -> i).average().orElse(0));
    }
    public Map<String, Double> averages() {
        Map<String, Double> out = new HashMap<>();
        map.forEach((k, v) -> out.put(k, v.stream().mapToInt(i -> i).average().orElse(0)));
        return out;
    }
}
