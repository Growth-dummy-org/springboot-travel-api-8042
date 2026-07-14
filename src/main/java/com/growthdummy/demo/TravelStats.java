package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 5). */
public final class TravelStats {

    private TravelStats() {
    }

    public static int count(List<Travel> items) {
        return items == null ? 0 : items.size();
    }
}
