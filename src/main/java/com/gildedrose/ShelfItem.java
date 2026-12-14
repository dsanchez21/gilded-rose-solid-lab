package com.gildedrose;

abstract class ShelfItem{

    protected int MIN_QUALITY = 0;
    protected int MAX_QUALITY = 50;
    protected int BACKSTAGE_DOUBLE_INCREASE_DAYS = 10;
    protected int BACKSTAGE_TRIPLE_INCREASE_DAYS = 5;

    protected final Item item;
    ShelfItem(Item item){
        this.item = item;
    }
    void endOfDay(){
        updateQuality();
        item.sellIn = item.sellIn - 1;
    }
    protected abstract void updateQuality();

    protected boolean hasPassedSellByDate()
    {
        return this.item.sellIn <= 0;
    }

    protected void increaseQuality(int amount) {
        this.item.quality = Math.min(MAX_QUALITY, this.item.quality + amount);
    }

    protected void decreaseQuality(int amount) {
        this.item.quality = Math.max(MIN_QUALITY, this.item.quality - amount);
    }
}