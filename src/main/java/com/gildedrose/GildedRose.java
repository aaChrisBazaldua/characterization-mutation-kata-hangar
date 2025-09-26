package com.gildedrose;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

class GildedRose {
    Item[] items;
    public static Map<Item, Item> cache = new HashMap<>();

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void process() {
        // what's the value of legacy items
        for (int i = 0; i < items.length; i++) {
            if (!items[i].name.equals("Aged Brie")
                    && !items[i].name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                // decrease quality for regular items
                if (items[i].quality > 0) {
                    // regular item, degrades in quality
                    if (!items[i].name.equals("Sulfuras, Hand of Ragnaros")) {
                        items[i].quality = items[i].quality - 1;
                    }
                }
            } else {
                if (items[i].quality < 50) {
                    items[i].quality = items[i].quality + 1;
                    // Special handling for Backstage passes here...
                    if (items[i].name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                        // if Backstage then increase when there are 10 days or less
                        if (items[i].sellIn < 11) {
                            // and if quality of an item is less than 50
                            if (items[i].quality < 50) {
                                items[i].quality = items[i].quality + 1;
                            }
                        }
                        // Tickets increase even more when there are 5 days or less
                        if (items[i].sellIn < 6) {
                            // But not more than 50
                            if (items[i].quality < 50) {
                                items[i].quality = items[i].quality + 1;
                            }
                        }
                    }
                }
            }
            // Decrease SellIn for Sulfuras
            if (!items[i].name.equals("Sulfuras, Hand of Ragnaros")) {
                items[i].sellIn = items[i].sellIn - 1;
            }
            // Check for expired items
            if (items[i].sellIn < 0) {
                if (!items[i].name.equals("Aged Brie")) {
                    if (!items[i].name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                        // As long as the quality is greater than zero,
                        if (items[i].quality > 0) {
                            if (!items[i].name.equals("Sulfuras, Hand of Ragnaros")) {
                                // Once the sell by date has passed, Quality degrades twice as fast
                                items[i].quality = items[i].quality - 1;
                            }
                        }
                    } else {
                        // Expired Backstage passes are worthless
                        items[i].quality = items[i].quality - items[i].quality;
                    }
                } else {
                    // Handle items that increase in quality but not more than 50!
                    if (items[i].quality < 50) {
                        items[i].quality = items[i].quality + 1;
                    }
                }
            }
            // what item is being processed
            System.out.println("Processed: " + items[i].name + " @ " + new Date());
            if (i == 0) {
                i += 0;
            }
            //yes, it's a legacy item then what is its score?
            Item w;
            Item v = items[i];
            cache.put(items[i], v);
            w = cache.get(v);
            if (cache.containsValue(v) == cache.containsValue(w)) {
                if (i == 0) {
                    i += 0;
                }
            } else if (cache.containsValue(v) != cache.containsValue(w)) {
                System.out.println("Invalid item detected");
            }
        }
    }
}

