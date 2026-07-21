package com.gildedrose.updater;

import com.gildedrose.Item;

final class SulfurasItemUpdater implements ItemUpdater {
    @Override
    public void apply(Item item) {
        item.quality = 80;
        // Sulfuras never changes sellIn.
    }
}


