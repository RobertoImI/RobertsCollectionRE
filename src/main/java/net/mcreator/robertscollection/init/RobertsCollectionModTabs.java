/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.robertscollection.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.robertscollection.RobertsCollectionMod;

public class RobertsCollectionModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, RobertsCollectionMod.MODID);
	public static final RegistryObject<CreativeModeTab> ROBERTS_COLLECTION_TAB = REGISTRY.register("roberts_collection_tab",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.roberts_collection.roberts_collection_tab")).icon(() -> new ItemStack(RobertsCollectionModBlocks.VAULT_BOY.get())).displayItems((parameters, tabData) -> {
				tabData.accept(RobertsCollectionModBlocks.COLLECTION_BOX_1.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.CRASH_BANDICOOT.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.VAULT_BOY.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.KRATOS.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.LARA_CROFT.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.LINK.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.MASTER_CHIEF.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.PAC_MAN.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.PONG.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.SONIC_THE_HEDGEHOG.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.SUPER_MARIO_BROS.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.ALOY.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.CHUN_LI.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.RYU.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.CLOUD_STRIFE.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.AERITH_GAINSBOROUGH.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.ELLIE_WILLIAMS.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.JOEL_MILLER.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.LEON_SCOTT_KENNEDY.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.EZIO_AUDITORE.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.TIFA_LOCKHART.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.COLLECTION_BOX_2.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.PRINCEOF_PERSIA.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.SAMUS_ARAN.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.SOLID_SNAKE.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.AKI_HAYAKAWA.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.DENJI.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.HIMENO.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.MAKIMA.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.POWER.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.SIMON_GHOST_RILEY.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.MEGA_MAN.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.SOLAIREOF_ASTORA.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.CAPTAIN_JACK_SPARROW.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.DIPPER_PINES.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.MABEL_PINES.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.JOHN_WICK.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.THE_MANDALORIAN.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.AI_HOSHINO.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.HIRO.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.ZERO_TWO.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.ISAAC_CLARKE.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.COLLECTION_BOX_3.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.MADELINE.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.THEO.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.MEGUMI_FUSHIGURO.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.NOBARA_KUGISAKI.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.SATORU_GOJO.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.YUJI_ITADORI.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.MONIKA.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.NATSUKI.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.SAYORI.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.YURI.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.NATSUKI_SUBARU.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.EMILIA.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.REM.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.RAM.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.CAITLYN_KIRAMMAN.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.VI.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.JINX.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.DOOM_SLAYER.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.POMNI.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.THE_EMPLOYEE.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.SPECIAL_ALEX.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.SPECIAL_STEVE.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.THE_OVERWORLD.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.JINX_ARCANE.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.WALTER_WHITE.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.COLLECTION_BOX_4.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.EKKO.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.JAYCE.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.SILCO.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.VIKTOR.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.SAN_PRINCESS_MONONOKE.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.SAITAMA.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.GENOS.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.TATSUMAKI.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.MUMEN_RIDER.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.SUNG_JIN_WOO.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.CHA_HAE_IN.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.RUMI.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.MIRA.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.ZOEY.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.GREEN_GOBLIN.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.MYSTERIO.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.VENOM.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.THOMAS_BANGALTER.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.GUY_MANUEL.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.SPIDER_MAN.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.FRIEREN.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.FERN.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.STARK.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.HIMMEL.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.SEONG_GI_HUN.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.KANG_SAE_BYEOK.get().asItem());
				tabData.accept(RobertsCollectionModBlocks.FRONT_MAN.get().asItem());
			}).build());
}