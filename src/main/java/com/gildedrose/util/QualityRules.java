package com.gildedrose.util;

import com.gildedrose.Item;

public final class QualityRules {
    private QualityRules() {
    }

    public static void increment(Item item, int amount) {
        item.quality = Math.min(item.quality + amount, 50);
    }

    public static void decrement(Item item, int amount) {
        item.quality = Math.max(item.quality - amount, 0);
    }
}


