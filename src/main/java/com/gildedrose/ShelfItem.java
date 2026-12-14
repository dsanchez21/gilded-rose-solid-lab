package com.gildedrose;

abstract class ShelfItem{
    protected final Item item;
    ShelfItem(Item item){
        this.item = item;
    }
    void endOfDay(){
        updateQuality();
        item.sellIn = item.sellIn - 1;
    }
    protected abstract void updateQuality();

    protected abstract boolean hasPassedSellByDate(Item item) {
        return item.sellIn <= 0;
    }

    protected abstract void increaseQuality(Item item, int amount) {
        item.quality = Math.min(MAX_QUALITY, item.quality + amount);
    }

    protected abstract void decreaseQuality(Item item, int amount) {
        item.quality = Math.max(MIN_QUALITY, item.quality - amount);
    }
}