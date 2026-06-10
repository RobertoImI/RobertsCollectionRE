package net.mcreator.robertscollection.catalog;

public enum RCCatalogRarity {
    COMMON("catalog.roberts_collection.rarity.common", 0xFFFFFFFF), RARE("catalog.roberts_collection.rarity.rare", 0xFF55FFFF), EPIC("catalog.roberts_collection.rarity.epic", 0xFFFF55FF), SPECIAL("catalog.roberts_collection.rarity.special", 0xFFFFAA00);

    private final String translationKey;
    private final int color;

    RCCatalogRarity(String translationKey, int color) {
        this.translationKey = translationKey;
        this.color = color;
    }

    public String translationKey() { return translationKey; }
    public int color() { return color; }
}
