package net.mcreator.robertscollection.catalog;

import net.minecraft.resources.ResourceLocation;

public record RCCatalogFigure(String id, String translationKey, RCCatalogCategory category, RCCatalogRarity rarity, boolean special, ResourceLocation colorTexture, ResourceLocation grayTexture) {
}
