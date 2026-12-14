package com.gildedrose;

class GildedRose {
    
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String CONJURED = "Conjured";

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            endOfDay(item);
        }
    }

    private void endOfDay(Item item) {
        if (isLegendary(item)) {
            return;
        }
        updateItemQuality(item);
        item.sellIn = item.sellIn - 1;
    }

    private void updateItemQuality(Item item) {
        if (item.name.equals(AGED_BRIE)) {
            new AgedBrie(item).updateQuality();
        } else if (item.name.equals(BACKSTAGE_PASS)) {
            new BackstagePass(item).updateQuality();
        } else if (item.name.startsWith(CONJURED)) {
            new ConjuredItem(item).updateQuality();
        } else {
            new NormalItem(item).updateQuality();
        }
    }


    private boolean isLegendary(Item item) {
        return item.name.equals(SULFURAS);
    }

}
