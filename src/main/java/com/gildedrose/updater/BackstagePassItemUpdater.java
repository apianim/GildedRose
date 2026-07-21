package com.gildedrose.updater;

import com.gildedrose.Item;
import com.gildedrose.util.QualityRules;

final class BackstagePassItemUpdater implements ItemUpdater {
    @Override
    public void apply(Item item) {
        if (item.sellIn <= 5) {
            QualityRules.increment(item, 3);
        } else if (item.sellIn <= 10) {
            QualityRules.increment(item, 2);
        } else {
            QualityRules.increment(item, 1);
        }

        item.sellIn--;

        if (item.sellIn < 0) {
            item.quality = 0;
        }
    }
}


