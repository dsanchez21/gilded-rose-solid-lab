package com.gildedrose;

class AgedBrie extends ShelfItem {
    AgedBrie(Item item) { super(item); }
    @Override
    protected void updateQuality() { super.increaseQuality(super.hasPassedSellByDate() ? 2 : 1); }
    
}
