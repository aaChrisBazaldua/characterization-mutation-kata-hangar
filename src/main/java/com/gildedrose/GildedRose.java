package com.gildedrose;

class GildedRose {
    private static final int MAX_QUALITY = 50;
    private static final int MIN_QUALITY = 0;
    private static final int MIN_SELL_IN = 0;
    private static final int BACKSTAGE_PASS_DOUBLE_INCREASE_DAYS = 11;
    private static final int BACKSTAGE_PASS_TRIPLE_INCREASE_DAYS = 6;
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASSES = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void process() {
        for (Item item : items) {
            updateQuality(item);
            updateSellIn(item);
            updateQualityAfterSellByDate(item);
        }
    }

    private void updateQuality(Item item) {
        if (isRegularItem(item)) {
            decreaseQualityForRegularItem(item);
        } else {
            increaseQualityForSpecialItem(item);
        }
    }

    private void decreaseQualityForRegularItem(Item item) {
        if (item.quality > MIN_QUALITY && !SULFURAS.equals(item.name)) {
            item.quality--;
        }
    }

    private void increaseQualityForSpecialItem(Item item) {
        if (isItemQualityBelowMax(item)) {
            item.quality++;

            if (BACKSTAGE_PASSES.equals(item.name)) {
                applyBackstagePassRules(item);
            }
        }
    }

    private void applyBackstagePassRules(Item item) {
        if (item.quality >= MAX_QUALITY) {
            return;
        }
        if (item.sellIn < BACKSTAGE_PASS_DOUBLE_INCREASE_DAYS) {
            item.quality++;
        }
        if (item.sellIn < BACKSTAGE_PASS_TRIPLE_INCREASE_DAYS && item.quality < MAX_QUALITY) {
            item.quality++;
        }
    }

    private void updateSellIn(Item item) {
        if (!SULFURAS.equals(item.name)) {
            item.sellIn--;
        }
    }

    private void updateQualityAfterSellByDate(Item item) {
        if (item.sellIn < MIN_SELL_IN) {
            if (AGED_BRIE.equals(item.name)) {
                increaseQuality(item);
            } else if (BACKSTAGE_PASSES.equals(item.name)) {
                item.quality = 0;
            } else if (!SULFURAS.equals(item.name) && item.quality > MIN_QUALITY) {
                item.quality--;
            }
        }
    }

    private void increaseQuality(Item item) {
        if (isItemQualityBelowMax(item)) {
            item.quality++;
        }
    }

    private boolean isRegularItem(Item item) {
        return !AGED_BRIE.equals(item.name) && !BACKSTAGE_PASSES.equals(item.name);
    }

    private boolean isItemQualityBelowMax(Item item) {
        return item.quality < MAX_QUALITY;
    }
}
