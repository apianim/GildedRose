package com.gildedrose.updater;

import com.gildedrose.Item;
import com.gildedrose.util.QualityRules;

final class ConjuredItemUpdater implements ItemUpdater {
    @Override
    public void apply(Item item) {
        QualityRules.decrement(item, 2);
        item.sellIn--;
        if (item.sellIn < 0) {
            QualityRules.decrement(item, 2);
        }
    }
}


