package com.gildedrose;

class BackstagePass extends ShelfItem {
    BackstagePass(Item item) { super(item); }
    @Override
    protected void updateQuality() { updateBackstagePass(item); 
    }

    private void updateBackstagePass(Item item) {
        if (super.hasPassedSellByDate()) {
            item.quality = MIN_QUALITY;
            return;
        }
        super.increaseQuality( backstagePassIncrease(item.sellIn));
    }

    private int backstagePassIncrease(int daysToConcert) {
        if (daysToConcert <= BACKSTAGE_TRIPLE_INCREASE_DAYS) {
            return 3;
        }
        if (daysToConcert <= BACKSTAGE_DOUBLE_INCREASE_DAYS) {
            return 2;
        }
        return 1;
    }

    
}