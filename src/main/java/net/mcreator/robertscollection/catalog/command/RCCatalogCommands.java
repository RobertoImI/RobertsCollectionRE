package net.mcreator.robertscollection.catalog.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mcreator.robertscollection.catalog.RCCatalogProgress;
import net.mcreator.robertscollection.catalog.RCCatalogRegistry;
import net.mcreator.robertscollection.catalog.network.RCCatalogSyncMessage;

@Mod.EventBusSubscriber(modid = "roberts_collection")
public final class RCCatalogCommands {
    private RCCatalogCommands() {}

    @SubscribeEvent
    public static void register(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        dispatcher.register(Commands.literal("rc").then(Commands.literal("catalog")
                .executes(context -> open(context.getSource()))
                .then(Commands.literal("grant").requires(source -> source.hasPermission(2)).then(Commands.argument("jugador", EntityArgument.player()).then(figureArgument().executes(context -> grant(context.getSource(), EntityArgument.getPlayer(context, "jugador"), StringArgumentType.getString(context, "figure_id"))))))
                .then(Commands.literal("revoke").requires(source -> source.hasPermission(2)).then(Commands.argument("jugador", EntityArgument.player()).then(figureArgument().executes(context -> revoke(context.getSource(), EntityArgument.getPlayer(context, "jugador"), StringArgumentType.getString(context, "figure_id"))))))));
    }

    private static com.mojang.brigadier.builder.RequiredArgumentBuilder<CommandSourceStack, String> figureArgument() {
        return Commands.argument("figure_id", StringArgumentType.word()).suggests((context, builder) -> SharedSuggestionProvider.suggest(RCCatalogRegistry.ids(), builder));
    }

    private static int open(CommandSourceStack source) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        RCCatalogSyncMessage.send(source.getPlayerOrException(), true);
        return 1;
    }

    private static int grant(CommandSourceStack source, ServerPlayer player, String id) {
        if (!validate(source, id)) return 0;
        boolean changed = RCCatalogProgress.markOwned(source.getServer(), player.getUUID(), id);
        source.sendSuccess(() -> Component.translatable(changed ? "commands.roberts_collection.catalog.granted" : "commands.roberts_collection.catalog.already_owned", id, player.getDisplayName()), true);
        return changed ? 1 : 0;
    }

    private static int revoke(CommandSourceStack source, ServerPlayer player, String id) {
        if (!validate(source, id)) return 0;
        boolean changed = RCCatalogProgress.revokeOwned(source.getServer(), player.getUUID(), id);
        source.sendSuccess(() -> Component.translatable(changed ? "commands.roberts_collection.catalog.revoked" : "commands.roberts_collection.catalog.not_owned", id, player.getDisplayName()), true);
        return changed ? 1 : 0;
    }

    private static boolean validate(CommandSourceStack source, String id) {
        if (RCCatalogRegistry.contains(id)) return true;
        source.sendFailure(Component.translatable("commands.roberts_collection.catalog.unknown", id));
        return false;
    }
}
