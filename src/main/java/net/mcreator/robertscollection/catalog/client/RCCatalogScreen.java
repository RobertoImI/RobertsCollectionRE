package net.mcreator.robertscollection.catalog.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.mcreator.robertscollection.RobertsCollectionMod;
import net.mcreator.robertscollection.catalog.RCCatalogCategory;
import net.mcreator.robertscollection.catalog.RCCatalogFigure;
import net.mcreator.robertscollection.catalog.RCCatalogRegistry;
import net.mcreator.robertscollection.catalog.network.RCCatalogToggleMessage;

import java.util.ArrayList;
import java.util.List;

public class RCCatalogScreen extends Screen {
    private static final ResourceLocation BACKGROUND = texture("ui/catalog_background.png");
    private static final int SIDEBAR_WIDTH = 116;
    private RCCatalogCategory category = RCCatalogCategory.ALL;
    private int panelX, panelY, panelWidth, panelHeight, gridX, gridY, gridWidth, gridHeight, columns, cellSize, scroll, rowHeight;

    public RCCatalogScreen() { super(Component.translatable("catalog.roberts_collection.title")); }

    private static ResourceLocation texture(String path) { return ResourceLocation.fromNamespaceAndPath("roberts_collection", "textures/gui/catalog/" + path); }

    @Override
    protected void init() {
        panelWidth = Math.min(900, Math.max(300, width - 24));
        panelHeight = Math.min(520, Math.max(220, height - 24));
        panelX = (width - panelWidth) / 2;
        panelY = (height - panelHeight) / 2;
        gridX = panelX + SIDEBAR_WIDTH + 16;
        gridY = panelY + 48;
        gridWidth = panelWidth - SIDEBAR_WIDTH - 28;
        gridHeight = panelHeight - 62;
        cellSize = Math.max(46, Math.min(76, gridWidth / 4));
        columns = Math.max(1, gridWidth / cellSize);
        // Shrinks the category rows when the window is too short to show them all.
        rowHeight = Math.min(44, (panelHeight - 40) / RCCatalogCategory.values().length);
        clampScroll();
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        renderBackground(graphics);
        RenderSystem.enableBlend();
        graphics.blit(BACKGROUND, panelX, panelY, 0, 0, panelWidth, panelHeight, 1920, 1080);
        graphics.fill(panelX, panelY, panelX + panelWidth, panelY + panelHeight, 0x66000000);
        graphics.fill(panelX + SIDEBAR_WIDTH, panelY, panelX + SIDEBAR_WIDTH + 1, panelY + panelHeight, 0x99FFFFFF);
        graphics.drawString(font, title, panelX + SIDEBAR_WIDTH + 16, panelY + 13, 0xFFFFFFFF, true);
        renderCounter(graphics);
        renderCategories(graphics, mouseX, mouseY);
        RCCatalogFigure hovered = renderFigures(graphics, mouseX, mouseY);
        if (hovered != null) renderFigureTooltip(graphics, hovered, mouseX, mouseY);
        RenderSystem.disableBlend();
    }

    private void renderCounter(GuiGraphics graphics) {
        List<RCCatalogFigure> figures = RCCatalogRegistry.inCategory(category);
        long owned = figures.stream().filter(figure -> RCCatalogClientState.owns(figure.id())).count();
        Component counter = Component.translatable("catalog.roberts_collection.counter", owned, figures.size());
        graphics.drawString(font, counter, panelX + panelWidth - font.width(counter) - 12, panelY + 14, 0xFFE5D7A3, true);
    }

    private void renderCategories(GuiGraphics graphics, int mouseX, int mouseY) {
        int y = panelY + 34;
        boolean compact = rowHeight < 40;
        int boxHeight = rowHeight - (compact ? 3 : 6);
        int iconSize = boxHeight - 6;
        int lineGap = compact ? 10 : 14;
        int textY = (boxHeight - lineGap - 8) / 2;
        for (RCCatalogCategory value : RCCatalogCategory.values()) {
            boolean hovered = inside(mouseX, mouseY, panelX + 7, y, SIDEBAR_WIDTH - 14, boxHeight);
            int color = value == category ? 0xAA9A742D : hovered ? 0x88666666 : 0x55000000;
            graphics.fill(panelX + 7, y, panelX + SIDEBAR_WIDTH - 7, y + boxHeight, color);
            renderBlockIcon(graphics, categoryBlock(value), panelX + 11 + (32 - iconSize) / 2, y + 3, iconSize, false);
            String name = font.plainSubstrByWidth(Component.translatable(value.translationKey()).getString(), SIDEBAR_WIDTH - 56);
            graphics.drawString(font, name, panelX + 47, y + textY, 0xFFFFFFFF, true);
            List<RCCatalogFigure> figures = RCCatalogRegistry.inCategory(value);
            long owned = figures.stream().filter(figure -> RCCatalogClientState.owns(figure.id())).count();
            graphics.drawString(font, owned + "/" + figures.size(), panelX + 47, y + textY + lineGap, 0xFFCCCCCC, false);
            y += rowHeight;
        }
    }

    private RCCatalogFigure renderFigures(GuiGraphics graphics, int mouseX, int mouseY) {
        List<RCCatalogFigure> figures = RCCatalogRegistry.inCategory(category);
        RCCatalogFigure hoveredFigure = null;
        graphics.enableScissor(gridX, gridY, gridX + gridWidth, gridY + gridHeight);
        for (int index = 0; index < figures.size(); index++) {
            int column = index % columns;
            int row = index / columns;
            int x = gridX + column * cellSize;
            int y = gridY + row * cellSize - scroll;
            if (y + cellSize < gridY || y > gridY + gridHeight) continue;
            RCCatalogFigure figure = figures.get(index);
            boolean hovered = inside(mouseX, mouseY, x + 2, y + 2, cellSize - 6, cellSize - 6) && inside(mouseX, mouseY, gridX, gridY, gridWidth, gridHeight);
            graphics.fill(x + 2, y + 2, x + cellSize - 4, y + cellSize - 4, hovered ? 0xAAFFFFFF : 0x66000000);
            graphics.fill(x + 4, y + 4, x + cellSize - 6, y + cellSize - 6, 0xCC181818);
            boolean owned = RCCatalogClientState.owns(figure.id());
            renderBlockIcon(graphics, figure.id(), x + 6, y + 6, cellSize - 16, !owned);
            if (hovered) hoveredFigure = figure;
        }
        graphics.disableScissor();
        return hoveredFigure;
    }

    private void renderFigureTooltip(GuiGraphics graphics, RCCatalogFigure figure, int mouseX, int mouseY) {
        boolean owned = RCCatalogClientState.owns(figure.id());
        List<Component> lines = new ArrayList<>();
        lines.add(Component.translatable(figure.translationKey()).withStyle(style -> style.withBold(true)));
        lines.add(Component.translatable(owned ? "catalog.roberts_collection.status.owned" : "catalog.roberts_collection.status.missing"));
        lines.add(Component.translatable("catalog.roberts_collection.tooltip.category", Component.translatable(figure.category().translationKey())));
        lines.add(Component.translatable(owned ? "catalog.roberts_collection.tooltip.click_unmark" : "catalog.roberts_collection.tooltip.click_mark"));
        graphics.renderComponentTooltip(font, lines, mouseX, mouseY);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            int y = panelY + 34;
            for (RCCatalogCategory value : RCCatalogCategory.values()) {
                if (inside(mouseX, mouseY, panelX + 7, y, SIDEBAR_WIDTH - 14, rowHeight - (rowHeight < 40 ? 3 : 6))) { category = value; scroll = 0; return true; }
                y += rowHeight;
            }
            RCCatalogFigure clickedFigure = figureAt(mouseX, mouseY);
            if (clickedFigure != null) {
                RobertsCollectionMod.PACKET_HANDLER.sendToServer(new RCCatalogToggleMessage(clickedFigure.id()));
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double delta) {
        if (inside(mouseX, mouseY, gridX, gridY, gridWidth, gridHeight)) { scroll -= (int) (delta * 24); clampScroll(); return true; }
        return super.mouseScrolled(mouseX, mouseY, delta);
    }

    private RCCatalogFigure figureAt(double mouseX, double mouseY) {
        if (!inside(mouseX, mouseY, gridX, gridY, gridWidth, gridHeight)) return null;
        List<RCCatalogFigure> figures = RCCatalogRegistry.inCategory(category);
        for (int index = 0; index < figures.size(); index++) {
            int x = gridX + (index % columns) * cellSize;
            int y = gridY + (index / columns) * cellSize - scroll;
            if (inside(mouseX, mouseY, x + 2, y + 2, cellSize - 6, cellSize - 6)) return figures.get(index);
        }
        return null;
    }

    private void clampScroll() {
        int rows = (int) Math.ceil(RCCatalogRegistry.inCategory(category).size() / (double) Math.max(columns, 1));
        int max = Math.max(0, rows * cellSize - gridHeight);
        scroll = Math.max(0, Math.min(scroll, max));
    }

    private static boolean inside(double mouseX, double mouseY, int x, int y, int w, int h) { return mouseX >= x && mouseX < x + w && mouseY >= y && mouseY < y + h; }

    private static String categoryBlock(RCCatalogCategory category) {
        return switch (category) {
            case ALL, BOX_SET_1 -> "collection_box_1";
            case BOX_SET_2 -> "collection_box_2";
            case BOX_SET_3 -> "collection_box_3";
            case BOX_SET_4 -> "collection_box_4";
            case BOX_SET_5 -> "collection_box_5";
            case SPECIALS -> "special_steve";
        };
    }

    private static void renderBlockIcon(GuiGraphics graphics, String blockId, int x, int y, int size, boolean darkened) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath("roberts_collection", blockId);
        ItemStack stack = new ItemStack(BuiltInRegistries.BLOCK.get(id));
        float scale = size / 16.0F;
        graphics.pose().pushPose();
        graphics.pose().translate(x, y, 0);
        graphics.pose().scale(scale, scale, 1.0F);
        graphics.renderItem(stack, 0, 0);
        graphics.pose().popPose();
        if (darkened) {
            graphics.pose().pushPose();
            graphics.pose().translate(0, 0, 200);
            graphics.fill(x, y, x + size, y + size, 0x99000000);
            graphics.pose().popPose();
        }
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
