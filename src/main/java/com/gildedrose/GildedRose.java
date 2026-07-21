package com.gildedrose;

import com.gildedrose.updater.ItemUpdater;
import com.gildedrose.updater.ItemUpdaterResolver;

class GildedRose {
    Item[] items;
    private final ItemUpdaterResolver updaterResolver;

    public GildedRose(Item[] items) {
        this.items = items;
        this.updaterResolver = new ItemUpdaterResolver();
    }

    public void updateQuality() {
        for (Item item : items) {
            // Normalize the item name for case-insensitive and trimmed lookup
            String normalizedName = item.name.trim().toLowerCase();

            ItemUpdater updater = updaterResolver.resolve(normalizedName);
            updater.update(item);
        }
    }
}
