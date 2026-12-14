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
    protected abstact void updateQuality();
}