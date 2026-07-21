package com.gildedrose.updater;

import com.gildedrose.Item;

public interface ItemUpdater {
    default void update(Item item) {
        apply(item);
    }

    void apply(Item item);
}


