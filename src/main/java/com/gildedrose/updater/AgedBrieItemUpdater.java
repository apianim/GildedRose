package com.gildedrose.updater;

import com.gildedrose.Item;
import com.gildedrose.util.QualityRules;

final class AgedBrieItemUpdater implements ItemUpdater {
    @Override
    public void apply(Item item) {
        QualityRules.increment(item, 1);
        item.sellIn--;
        if (item.sellIn < 0) {
            QualityRules.increment(item, 1);
        }
    }
}


