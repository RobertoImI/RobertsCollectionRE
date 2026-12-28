package net.mcreator.robertscollection.catalog;

public enum RCCatalogCategory {
    ALL("catalog.roberts_collection.category.all"), BOX_SET_1("catalog.roberts_collection.category.box_set_1"), BOX_SET_2("catalog.roberts_collection.category.box_set_2"), BOX_SET_3("catalog.roberts_collection.category.box_set_3"), BOX_SET_4("catalog.roberts_collection.category.box_set_4"), BOX_SET_5("catalog.roberts_collection.category.box_set_5"), SPECIALS("catalog.roberts_collection.category.specials");

    private final String translationKey;

    RCCatalogCategory(String translationKey) {
        this.translationKey = translationKey;
    }

    public String translationKey() {
        return translationKey;
    }
}
