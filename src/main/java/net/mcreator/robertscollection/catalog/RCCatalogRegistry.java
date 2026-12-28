package net.mcreator.robertscollection.catalog;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class RCCatalogRegistry {
    private static final String MODID = "roberts_collection";
    private static final Map<String, RCCatalogFigure> FIGURES = new LinkedHashMap<>();

    static {
        box(RCCatalogCategory.BOX_SET_1, RCCatalogRarity.COMMON, "crash_bandicoot", "vault_boy", "kratos", "lara_croft", "link", "master_chief", "pac_man", "pong", "sonic_the_hedgehog", "super_mario_bros", "aloy", "chun_li", "ryu", "cloud_strife", "aerith_gainsborough", "ellie_williams", "joel_miller", "leon_scott_kennedy", "ezio_auditore", "tifa_lockhart");
        box(RCCatalogCategory.BOX_SET_2, RCCatalogRarity.RARE, "princeof_persia", "samus_aran", "solid_snake", "aki_hayakawa", "denji", "himeno", "makima", "power", "simon_ghost_riley", "mega_man", "solaireof_astora", "captain_jack_sparrow", "dipper_pines", "mabel_pines", "john_wick", "the_mandalorian", "ai_hoshino", "hiro", "zero_two", "isaac_clarke");
        box(RCCatalogCategory.BOX_SET_3, RCCatalogRarity.EPIC, "madeline", "theo", "megumi_fushiguro", "nobara_kugisaki", "satoru_gojo", "yuji_itadori", "monika", "natsuki", "sayori", "yuri", "natsuki_subaru", "emilia", "rem", "ram", "caitlyn_kiramman", "vi", "jinx", "doom_slayer", "pomni", "the_employee");
        box(RCCatalogCategory.BOX_SET_4, RCCatalogRarity.EPIC, "ekko", "jayce", "silco", "viktor", "san_princess_mononoke", "saitama", "genos", "tatsumaki", "mumen_rider", "sung_jin_woo", "cha_hae_in", "rumi", "mira", "zoey", "green_goblin", "mysterio", "venom", "thomas_bangalter", "guy_manuel", "spider_man");
        box(RCCatalogCategory.BOX_SET_5, RCCatalogRarity.EPIC, "frieren", "fern", "stark", "himmel", "seong_gi_hun", "kang_sae_byeok", "front_man", "square_guard", "triangle_guard", "circle_guard", "charlie_morningstar", "vaggie", "angel_dust", "alastor", "vox", "tanjiro_kamado", "nezuko_kamado", "inosuke_hashibira", "zenitsu_agatsuma", "muzan_kibutsuji");
        box(RCCatalogCategory.SPECIALS, RCCatalogRarity.SPECIAL, "walter_white", "jinx_arcane", "the_overworld", "special_steve", "special_alex");
    }

    private RCCatalogRegistry() {}

    private static void box(RCCatalogCategory category, RCCatalogRarity rarity, String... ids) {
        for (String id : ids) register(id, category, rarity, category == RCCatalogCategory.SPECIALS);
    }

    private static void register(String id, RCCatalogCategory category, RCCatalogRarity rarity, boolean special) {
        if (!id.matches("[a-z0-9_]+") || FIGURES.containsKey(id)) throw new IllegalStateException("Invalid or duplicate catalog figure id: " + id);
        FIGURES.put(id, new RCCatalogFigure(id, "block." + MODID + "." + id, category, rarity, special, texture(id, "color"), texture(id, "gray")));
    }

    private static ResourceLocation texture(String id, String variant) {
        return ResourceLocation.fromNamespaceAndPath(MODID, "textures/gui/catalog/figures/" + id + "_" + variant + ".png");
    }

    public static Collection<RCCatalogFigure> all() { return Collections.unmodifiableCollection(FIGURES.values()); }
    public static Optional<RCCatalogFigure> get(String id) { return Optional.ofNullable(FIGURES.get(id)); }
    public static boolean contains(String id) { return FIGURES.containsKey(id); }
    public static List<String> ids() { return List.copyOf(FIGURES.keySet()); }
    public static List<RCCatalogFigure> inCategory(RCCatalogCategory category) {
        if (category == RCCatalogCategory.ALL) return new ArrayList<>(FIGURES.values());
        return FIGURES.values().stream().filter(figure -> figure.category() == category).toList();
    }
    public static Optional<RCCatalogFigure> fromBlock(Block block) {
        ResourceLocation key = BuiltInRegistries.BLOCK.getKey(block);
        return key.getNamespace().equals(MODID) ? get(key.getPath()) : Optional.empty();
    }
}
