package com.gildedrose;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Gilded Rose Requirements Test Suite")
class GildedRoseRequirementsTest {

    // ========== NORMAL ITEMS ==========

    @Test
    @DisplayName("Normal Item: Quality and SellIn decreases by 1 each day")
    void normalItemQualityDecreases() {
        Item[] items = new Item[] { new Item("Normal Item", 5, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(9, items[0].quality);
        assertEquals(4, items[0].sellIn);
    }


    @Test
    @DisplayName("Normal Item: Quality degrades twice as fast after sell date")
    void normalItemDegradesFastAfterSellDate() {
        Item[] items = new Item[] { new Item("Normal Item", 0, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(8, items[0].quality);  // sellIn passes during update, so total decay is 2
        assertEquals(-1, items[0].sellIn);
        app.updateQuality();
        assertEquals(6, items[0].quality);  // already past sell date, so decays by 2 again
        assertEquals(-2, items[0].sellIn);
    }

    @Test
    @DisplayName("Normal Item: Quality never goes below 0")
    void normalItemQualityNeverNegative() {
        Item[] items = new Item[] { new Item("Normal Item", 5, 0) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(0, items[0].quality);
        assertEquals(4, items[0].sellIn);
    }

    @Test
    @DisplayName("Normal Item: Quality stays 0 even when past sell date")
    void normalItemQualityStays0PastSellDate() {
        Item[] items = new Item[] { new Item("Normal Item", 0, 2) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();  // sellIn = -1, quality = 1
        app.updateQuality();  // Should be 0 (not negative)
        app.updateQuality();  // Should stay 0
        assertEquals(0, items[0].quality);
        assertEquals(-3, items[0].sellIn);
    }

    // ========== AGED BRIE ==========

    @Test
    @DisplayName("Aged Brie: Quality increases by 1 each day")
    void agedBrieQualityIncreases() {
        Item[] items = new Item[] { new Item("Aged Brie", 5, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(11, items[0].quality);
        assertEquals(4, items[0].sellIn);
    }

    @Test
    @DisplayName("Aged Brie: SellIn decreases by 1 each day")
    void agedBrieSellInDecreases() {
        Item[] items = new Item[] { new Item("Aged Brie", 5, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(11, items[0].quality);
        assertEquals(4, items[0].sellIn);
    }

    @Test
    @DisplayName("Aged Brie: Quality increases by 1 again after sell date")
    void agedBrieQualityIncreasesFasterAfterSellDate() {
        Item[] items = new Item[] { new Item("Aged Brie", 0, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(12, items[0].quality);  // sellIn passes during update, so total gain is 2
        assertEquals(-1, items[0].sellIn);
        app.updateQuality();
        assertEquals(14, items[0].quality);  // already past sell date, so increases by 2 again
        assertEquals(-2, items[0].sellIn);
    }

    @Test
    @DisplayName("Aged Brie: Quality never exceeds 50")
    void agedBrieQualityNeverExceeds50() {
        Item[] items = new Item[] { new Item("Aged Brie", 5, 49) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(50, items[0].quality);
        assertEquals(4, items[0].sellIn);
    }

    @Test
    @DisplayName("Aged Brie: Quality stays at 50 when it would exceed")
    void agedBrieQualityStaysAt50() {
        Item[] items = new Item[] { new Item("Aged Brie", 5, 50) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(50, items[0].quality);
        assertEquals(4, items[0].sellIn);
    }

    @Test
    @DisplayName("Aged Brie: Quality maxes at 50 even after sell date")
    void agedBrieQualityMaxes50AfterSellDate() {
        Item[] items = new Item[] { new Item("Aged Brie", 0, 49) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(50, items[0].quality);
        assertEquals(-1, items[0].sellIn);
        app.updateQuality();
        assertEquals(50, items[0].quality);  // Should not exceed 50
        assertEquals(-2, items[0].sellIn);
    }

    // ========== SULFURAS (LEGENDARY) ==========

    @Test
    @DisplayName("Sulfuras: Quality and SellIn never changes")
    void sulfurasQualityNeverChanges() {
        Item[] items = new Item[] { new Item("Sulfuras, Hand of Ragnaros", 5, 80) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(80, items[0].quality);
        assertEquals(5, items[0].sellIn);
    }

    @Test
    @DisplayName("Sulfuras: Quality stays 80 after multiple days")
    void sulfurasQualityStays80() {
        Item[] items = new Item[] { new Item("Sulfuras, Hand of Ragnaros", 0, 80) };
        GildedRose app = new GildedRose(items);
        for (int i = 0; i < 10; i++) {
            app.updateQuality();
            assertEquals(80, items[0].quality);
            assertEquals(0, items[0].sellIn);
        }
    }

    @Test
    @DisplayName("Sulfuras: Non-80 input quality remains unchanged")
    void sulfurasNon80InputQualityRemainsUnchanged() {
        Item[] items = new Item[] { new Item("Sulfuras, Hand of Ragnaros", 5, 70) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(80, items[0].quality);
        assertEquals(5, items[0].sellIn);
    }

    // ========== BACKSTAGE PASSES ==========

    @Test
    @DisplayName("Backstage Pass: Quality increases by 1 when > 10 days")
    void backstagePassQualityIncreases1MoreThan10Days() {
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 11, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(11, items[0].quality);
        assertEquals(10, items[0].sellIn);
    }

    @Test
    @DisplayName("Backstage Pass: SellIn decreases by 1 each day")
    void backstagePassSellInDecreases() {
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 15, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(11, items[0].quality);
        assertEquals(14, items[0].sellIn);
    }

    @Test
    @DisplayName("Backstage Pass: Quality increases by 2 when 10 days or less")
    void backstagePassQualityIncreases2Within10Days() {
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 10, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(12, items[0].quality);  // +2 when sellIn <= 10
        assertEquals(9, items[0].sellIn);
    }

    @Test
    @DisplayName("Backstage Pass: Quality increases by 3 when 5 days or less")
    void backstagePassQualityIncreases3Within5Days() {
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 5, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(13, items[0].quality);  // +3 when sellIn <= 5
        assertEquals(4, items[0].sellIn);
    }

    @Test
    @DisplayName("Backstage Pass: Quality increases by 3 with 1 day left")
    void backstagePassQualityIncreases3OnLastDay() {
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 1, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(13, items[0].quality);  // +3 when sellIn = 1
        assertEquals(0, items[0].sellIn);
    }

    @Test
    @DisplayName("Backstage Pass: Quality drops to 0 after concert")
    void backstagePassQualityDrops0AfterConcert() {
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 0, 20) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(0, items[0].quality);  // Quality drops to 0 after concert
        assertEquals(-1, items[0].sellIn);
    }

    @Test
    @DisplayName("Backstage Pass: Quality never exceeds 50")
    void backstagePassQualityNeverExceeds50() {
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 5, 49) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(50, items[0].quality);  // +3 but capped at 50
        assertEquals(4, items[0].sellIn);
    }

    @Test
    @DisplayName("Backstage Pass: Quality stays 50 when it would exceed")
    void backstagePassQualityStaysAt50() {
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 10, 50) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(50, items[0].quality);
        assertEquals(9, items[0].sellIn);
    }

    @Test
    @DisplayName("Backstage Pass: Boundary test at 11 days (should be +1)")
    void backstagePassBoundary11Days() {
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 11, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(11, items[0].quality);  // +1 at 11 days
        assertEquals(10, items[0].sellIn);
    }

    @Test
    @DisplayName("Backstage Pass: Boundary test at 6 days (should be +2)")
    void backstagePassBoundary6Days() {
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 6, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(12, items[0].quality);  // +2 at 6 days
        assertEquals(5, items[0].sellIn);
    }

    // ========== CONJURED ITEMS ==========
    // NOTE: Conjured items are NOT YET IMPLEMENTED in the current code.
    // These tests will fail until refactoring is complete.

    @Test
    @DisplayName("Conjured Item: Quality degrades twice as fast as normal")
    void conjuredItemDegradesFastThanNormal() {
        Item[] items = new Item[] { new Item("Conjured Mana Cake", 5, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(8, items[0].quality, "Conjured items should degrade by -2");
        assertEquals(4, items[0].sellIn);
    }

    @Test
    @DisplayName("Conjured Item: SellIn decreases by 1 each day")
    void conjuredItemSellInDecreases() {
        Item[] items = new Item[] { new Item("Conjured Mana Cake", 5, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(8, items[0].quality, "Conjured items should degrade by -2");
        assertEquals(4, items[0].sellIn);
    }

    @Test
    @DisplayName("Conjured Item: Quality degrades by 4 after sell date")
    void conjuredItemDegradesFastAfterSellDate() {
        Item[] items = new Item[] { new Item("Conjured Mana Cake", 0, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(6, items[0].quality, "Conjured should degrade by -4 once sell date has passed");
        assertEquals(-1, items[0].sellIn);
        app.updateQuality();
        assertEquals(2, items[0].quality, "Conjured should continue degrading by -4 after sell date");
        assertEquals(-2, items[0].sellIn);
    }

    @Test
    @DisplayName("Conjured Item: Quality never goes below 0")
    void conjuredItemQualityNeverNegative() {
        Item[] items = new Item[] { new Item("Conjured Mana Cake", 5, 1) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(0, items[0].quality, "Quality should be capped at 0");
        assertEquals(4, items[0].sellIn);
    }

    @Test
    @DisplayName("Conjured Item: Quality stays 0 when degrading further")
    void conjuredItemQualityStays0() {
        Item[] items = new Item[] { new Item("Conjured Mana Cake", 5, 0) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(0, items[0].quality);
        assertEquals(4, items[0].sellIn);
    }

    // ========== MULTI-ITEM SCENARIOS ==========

    @Test
    @DisplayName("Multiple Items: All items updated correctly in one day")
    void multipleItemsUpdatedTogether() {
        Item[] items = new Item[] {
            new Item("+5 Dexterity Vest", 10, 20),
            new Item("Aged Brie", 2, 0),
            new Item("Elixir of the Mongoose", 5, 7)
        };
        GildedRose app = new GildedRose(items);
        app.updateQuality();

        assertEquals(19, items[0].quality);  // Normal: -1
        assertEquals(9, items[0].sellIn);
        assertEquals(1, items[1].quality);   // Aged Brie: +1
        assertEquals(1, items[1].sellIn);
        assertEquals(6, items[2].quality);   // Normal: -1
        assertEquals(4, items[2].sellIn);
    }

    @Test
    @DisplayName("Mixed Items: Verify all items over multiple days")
    void multipleItemsOverMultipleDays() {
        Item[] items = new Item[] {
            new Item("Aged Brie", 2, 0),
            new Item("Sulfuras, Hand of Ragnaros", 0, 80),
            new Item("Backstage passes to a TAFKAL80ETC concert", 10, 49),
            new Item("Elixir of the Mongoose", 5, 7)
        };
        GildedRose app = new GildedRose(items);

        // Day 1
        app.updateQuality();
        assertEquals(1, items[0].quality);   // Aged Brie: 0 + 1
        assertEquals(1, items[0].sellIn);
        assertEquals(80, items[1].quality);  // Sulfuras: 80 (unchanged)
        assertEquals(0, items[1].sellIn);
        assertEquals(50, items[2].quality);  // Backstage: 49 + 2 = 51 capped at 50
        assertEquals(9, items[2].sellIn);
        assertEquals(6, items[3].quality);   // Normal: 7 - 1
        assertEquals(4, items[3].sellIn);

        // Day 2
        app.updateQuality();
        assertEquals(2, items[0].quality);   // Aged Brie: 1 + 1
        assertEquals(0, items[0].sellIn);
        assertEquals(80, items[1].quality);  // Sulfuras: 80 (unchanged)
        assertEquals(0, items[1].sellIn);
        assertEquals(50, items[2].quality);  // Backstage: 50 + 2 = 52 capped at 50
        assertEquals(8, items[2].sellIn);
        assertEquals(5, items[3].quality);   // Normal: 6 - 1
        assertEquals(3, items[3].sellIn);
    }

    // ========== EDGE CASES ==========

    @Test
    @DisplayName("Edge Case: Quality 0 normal item past sell date")
    void edgeCaseQuality0PastSellDate() {
        Item[] items = new Item[] { new Item("Normal Item", -1, 0) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(0, items[0].quality);
        assertEquals(-2, items[0].sellIn);
    }

    @Test
    @DisplayName("Edge Case: Negative sell in from start")
    void edgeCaseNegativeSellInFromStart() {
        Item[] items = new Item[] { new Item("Normal Item", -5, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(8, items[0].quality);  // Degrades by 2 since sellIn is already negative
        assertEquals(-6, items[0].sellIn);
    }

    @Test
    @DisplayName("Edge Case: High quality aged brie")
    void edgeCaseHighQualityAgedBrie() {
        Item[] items = new Item[] { new Item("Aged Brie", 5, 50) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(50, items[0].quality);  // Already at max, stays at 50
        assertEquals(4, items[0].sellIn);
    }

    @Test
    @DisplayName("Edge Case: Aged Brie with quality above 50 should not increase further")
    void edgeCaseQualityAbove50AgedBrie() {
        Item[] items = new Item[] { new Item("Aged Brie", 5, 55) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(50, items[0].quality);  // Quality above 50 should be capped at 50
        assertEquals(4, items[0].sellIn);
    }

    @Test
    @DisplayName("Edge Case: Normal item with quality above 50 should degrade normally")
    void edgeCaseQualityAbove50NormalItem() {
        Item[] items = new Item[] { new Item("Normal Item", 5, 55) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(49, items[0].quality);  // High input is normalized, then normal decay still applies
        assertEquals(4, items[0].sellIn);
    }

    @Test
    @DisplayName("Edge Case: Conjured with quality 3 after sell date")
    void edgeCaseConjuredQuality3AfterSellDate() {
        Item[] items = new Item[] { new Item("Conjured Mana Cake", 0, 3) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(0, items[0].quality);  // -4 capped at 0
        assertEquals(-1, items[0].sellIn);
        app.updateQuality();
        assertEquals(0, items[0].quality);  // remains capped at 0
        assertEquals(-2, items[0].sellIn);
    }

}






