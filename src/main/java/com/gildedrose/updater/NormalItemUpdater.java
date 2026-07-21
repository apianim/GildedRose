package com.gildedrose.updater;

import com.gildedrose.Item;
import com.gildedrose.util.QualityRules;

final class NormalItemUpdater implements ItemUpdater {
    @Override
    public void apply(Item item) {
        QualityRules.decrement(item, 1);
        item.sellIn--;
        if (item.sellIn < 0) {
            QualityRules.decrement(item, 1);
        }
    }
}


