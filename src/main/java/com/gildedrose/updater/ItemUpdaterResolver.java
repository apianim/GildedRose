package com.gildedrose.updater;

public final class ItemUpdaterResolver {
    private static final String AGED_BRIE = "aged brie";
    private static final String BACKSTAGE = "backstage passes to a tafkal80etc concert";
    private static final String SULFURAS = "sulfuras, hand of ragnaros";
    private static final String CONJURED_PREFIX = "conjured";

    private final ItemUpdater normal = new NormalItemUpdater();
    private final ItemUpdater agedBrie = new AgedBrieItemUpdater();
    private final ItemUpdater backstage = new BackstagePassItemUpdater();
    private final ItemUpdater sulfuras = new SulfurasItemUpdater();
    private final ItemUpdater conjured = new ConjuredItemUpdater();

    public ItemUpdater resolve(String normalizedName) {
        if (AGED_BRIE.equals(normalizedName)) {
            return agedBrie;
        }
        if (BACKSTAGE.equals(normalizedName)) {
            return backstage;
        }
        if (SULFURAS.equals(normalizedName)) {
            return sulfuras;
        }
        if (normalizedName.startsWith(CONJURED_PREFIX)) {
            return conjured;
        }
        return normal;
    }
}


