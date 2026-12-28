package net.mcreator.robertscollection.catalog.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.Util;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;
import net.mcreator.robertscollection.catalog.RCCatalogCategory;
import net.mcreator.robertscollection.catalog.RCCatalogFigure;
import net.mcreator.robertscollection.catalog.RCCatalogRegistry;
import net.mcreator.robertscollection.catalog.item.RCCatalogItems;
import net.mcreator.robertscollection.catalog.network.RCCatalogToggleMessage;

import java.util.ArrayList;
import java.util.List;

public class RCCatalogScreen extends Screen {
    private static final ResourceLocation BACKGROUND = texture("ui/catalog_background.png");
    private static final int SIDEBAR_WIDTH = 116;
    private RCCatalogCategory category = RCCatalogCategory.ALL;
    private int panelX, panelY, panelWidth, panelHeight, gridX, gridY, gridWidth, gridHeight, columns, cellSize, scroll, rowHeight;
    // Figure waiting for confirmation to be unmarked, or null when the pop-up is closed.
    private RCCatalogFigure confirming;
    private long confirmOpenedAt;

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
        // Same dark background as in 1.20.1, without the blur added by newer versions.
        renderTransparentBackground(graphics);
        RenderSystem.enableBlend();
        graphics.blit(BACKGROUND, panelX, panelY, 0, 0, panelWidth, panelHeight, 1920, 1080);
        graphics.fill(panelX, panelY, panelX + panelWidth, panelY + panelHeight, 0x66000000);
        graphics.fill(panelX + SIDEBAR_WIDTH, panelY, panelX + SIDEBAR_WIDTH + 1, panelY + panelHeight, 0x99FFFFFF);
        graphics.drawString(font, title, panelX + SIDEBAR_WIDTH + 16, panelY + 13, 0xFFFFFFFF, true);
        renderCounter(graphics);
        // While the pop-up is open nothing behind it reacts to the mouse.
        int catalogMouseX = confirming == null ? mouseX : -1;
        int catalogMouseY = confirming == null ? mouseY : -1;
        renderCategories(graphics, catalogMouseX, catalogMouseY);
        RCCatalogFigure hovered = renderFigures(graphics, catalogMouseX, catalogMouseY);
        if (hovered != null) renderFigureTooltip(graphics, hovered, mouseX, mouseY);
        if (confirming != null) renderConfirm(graphics, mouseX, mouseY);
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
            renderIcon(graphics, categoryIcon(value), panelX + 11 + (32 - iconSize) / 2, y + 3, iconSize, 0);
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
            renderIcon(graphics, blockStack(figure.id()), x + 6, y + 6, cellSize - 16, shade(figure.id()));
            if (hovered) hoveredFigure = figure;
        }
        graphics.disableScissor();
        return hoveredFigure;
    }

    private void renderFigureTooltip(GuiGraphics graphics, RCCatalogFigure figure, int mouseX, int mouseY) {
        boolean discovered = RCCatalogClientState.discovered(figure.id());
        boolean owned = RCCatalogClientState.owns(figure.id());
        List<Component> lines = new ArrayList<>();
        lines.add(Component.translatable(figure.translationKey()).withStyle(style -> style.withBold(true)));
        lines.add(Component.translatable(owned ? "catalog.roberts_collection.status.owned" : discovered ? "catalog.roberts_collection.status.unmarked" : "catalog.roberts_collection.status.missing"));
        lines.add(Component.translatable("catalog.roberts_collection.tooltip.category", Component.translatable(figure.category().translationKey())));
        if (discovered) lines.add(Component.translatable(owned ? "catalog.roberts_collection.tooltip.click_unmark" : "catalog.roberts_collection.tooltip.click_mark"));
        graphics.renderComponentTooltip(font, lines, mouseX, mouseY);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (confirming != null) return button != 0 || clickConfirm(mouseX, mouseY);
        if (button == 0) {
            int y = panelY + 34;
            for (RCCatalogCategory value : RCCatalogCategory.values()) {
                if (inside(mouseX, mouseY, panelX + 7, y, SIDEBAR_WIDTH - 14, rowHeight - (rowHeight < 40 ? 3 : 6))) { category = value; scroll = 0; return true; }
                y += rowHeight;
            }
            RCCatalogFigure clickedFigure = figureAt(mouseX, mouseY);
            if (clickedFigure != null) {
                clickFigure(clickedFigure);
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    private void clickFigure(RCCatalogFigure figure) {
        // Figures that were never obtained cannot be marked. The server checks it too.
        if (!RCCatalogClientState.discovered(figure.id())) return;
        if (!RCCatalogClientState.owns(figure.id())) {
            PacketDistributor.sendToServer(new RCCatalogToggleMessage(figure.id(), true));
            return;
        }
        confirming = figure;
        confirmOpenedAt = Util.getMillis();
        playClick();
    }

    /** Position of the pop-up and its text, shared by drawing and clicking so they always match. */
    private record ConfirmLayout(int x, int y, int width, int height, List<FormattedCharSequence> title, List<FormattedCharSequence> message, int buttonY, int buttonWidth) {
        int yesX() { return x + 14; }
        int noX() { return x + width - 14 - buttonWidth; }
    }

    private ConfirmLayout confirmLayout() {
        int popupWidth = Math.max(200, Math.min(250, panelWidth / 3));
        List<FormattedCharSequence> titleLines = font.split(Component.translatable("catalog.roberts_collection.confirm.title", Component.translatable(confirming.translationKey())), popupWidth - 28);
        List<FormattedCharSequence> messageLines = font.split(Component.translatable("catalog.roberts_collection.confirm.message"), popupWidth - 28);
        int buttonOffset = 14 + titleLines.size() * 10 + 13 + messageLines.size() * 10 + 10;
        int popupHeight = buttonOffset + 20 + 14;
        int x = (width - popupWidth) / 2;
        int y = (height - popupHeight) / 2;
        return new ConfirmLayout(x, y, popupWidth, popupHeight, titleLines, messageLines, y + buttonOffset, (popupWidth - 38) / 2);
    }

    private void renderConfirm(GuiGraphics graphics, int mouseX, int mouseY) {
        ConfirmLayout popup = confirmLayout();
        float progress = Math.min(1.0F, (Util.getMillis() - confirmOpenedAt) / 140.0F);
        float eased = 1.0F - (1.0F - progress) * (1.0F - progress);
        int x = popup.x(), y = popup.y(), right = x + popup.width(), bottom = y + popup.height(), centerX = x + popup.width() / 2;
        graphics.pose().pushPose();
        // In front of the figures, which are drawn as 3D items.
        graphics.pose().translate(0, 0, 400);
        graphics.fill(panelX, panelY, panelX + panelWidth, panelY + panelHeight, (int) (0xB0 * eased) << 24);
        // Grows slightly from its center when it opens.
        float scale = 0.92F + 0.08F * eased;
        graphics.pose().translate(width / 2.0F, height / 2.0F, 0);
        graphics.pose().scale(scale, scale, 1.0F);
        graphics.pose().translate(-width / 2.0F, -height / 2.0F, 0);

        graphics.fill(x + 3, y + 4, right + 3, bottom + 4, 0x70000000);
        graphics.fill(x, y, right, bottom, 0xFFE0A93B);
        graphics.fill(x + 1, y + 1, right - 1, bottom - 1, 0xFF070B1E);
        graphics.fillGradient(x + 3, y + 3, right - 3, bottom - 3, 0xFF1B2754, 0xFF0C1230);
        // Small golden corners, like the ones on the album.
        corner(graphics, x + 3, y + 3, 1, 1);
        corner(graphics, right - 4, y + 3, -1, 1);
        corner(graphics, x + 3, bottom - 4, 1, -1);
        corner(graphics, right - 4, bottom - 4, -1, -1);

        int lineY = y + 14;
        for (FormattedCharSequence line : popup.title()) {
            graphics.drawString(font, line, centerX - font.width(line) / 2, lineY, 0xFFFFD978, true);
            lineY += 10;
        }
        graphics.fill(x + 24, lineY + 3, right - 24, lineY + 4, 0x80E0A93B);
        lineY += 13;
        for (FormattedCharSequence line : popup.message()) {
            graphics.drawString(font, line, centerX - font.width(line) / 2, lineY, 0xFFC9D0E8, false);
            lineY += 10;
        }
        renderConfirmButton(graphics, popup, popup.yesX(), "catalog.roberts_collection.confirm.yes", mouseX, mouseY, 0xFFFFD978, 0xFFC98A22, 0xFFE3A93A, 0xFFFFFFFF);
        renderConfirmButton(graphics, popup, popup.noX(), "catalog.roberts_collection.confirm.no", mouseX, mouseY, 0xFF7E88AB, 0xFF343D61, 0xFF4B5684, 0xFFE6EAF8);
        graphics.pose().popPose();
    }

    private void renderConfirmButton(GuiGraphics graphics, ConfirmLayout popup, int x, String key, int mouseX, int mouseY, int border, int color, int hoverColor, int textColor) {
        int y = popup.buttonY(), right = x + popup.buttonWidth(), bottom = y + 20;
        boolean hovered = inside(mouseX, mouseY, x, y, popup.buttonWidth(), 20);
        graphics.fill(x, y, right, bottom, hovered ? 0xFFFFFFFF : border);
        graphics.fill(x + 1, y + 1, right - 1, bottom - 1, hovered ? hoverColor : color);
        graphics.fill(x + 1, bottom - 3, right - 1, bottom - 1, 0x40000000);
        Component label = Component.translatable(key);
        graphics.drawString(font, label, x + (popup.buttonWidth() - font.width(label)) / 2, y + 6, textColor, true);
    }

    private static void corner(GuiGraphics graphics, int x, int y, int directionX, int directionY) {
        graphics.fill(Math.min(x, x + 5 * directionX), y, Math.max(x, x + 5 * directionX) + 1, y + 1, 0xFFE0A93B);
        graphics.fill(x, Math.min(y, y + 5 * directionY), x + 1, Math.max(y, y + 5 * directionY) + 1, 0xFFE0A93B);
    }

    private boolean clickConfirm(double mouseX, double mouseY) {
        ConfirmLayout popup = confirmLayout();
        if (inside(mouseX, mouseY, popup.yesX(), popup.buttonY(), popup.buttonWidth(), 20)) {
            PacketDistributor.sendToServer(new RCCatalogToggleMessage(confirming.id(), false));
            confirming = null;
            playClick();
        } else if (inside(mouseX, mouseY, popup.noX(), popup.buttonY(), popup.buttonWidth(), 20)) {
            confirming = null;
            playClick();
        } else if (!inside(mouseX, mouseY, popup.x(), popup.y(), popup.width(), popup.height())) {
            confirming = null;
        }
        return true;
    }

    private void playClick() {
        minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0F));
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (confirming != null) {
            // Escape closes only the pop-up, not the whole catalog.
            if (keyCode == 256) confirming = null;
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (confirming != null) return true;
        if (inside(mouseX, mouseY, gridX, gridY, gridWidth, gridHeight)) { scroll -= (int) (scrollY * 24); clampScroll(); return true; }
        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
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

    private static ItemStack categoryIcon(RCCatalogCategory category) {
        return category == RCCatalogCategory.ALL ? new ItemStack(RCCatalogItems.COLLECTION_ALBUM.get()) : blockStack(categoryBlock(category));
    }

    private static ItemStack blockStack(String blockId) {
        return new ItemStack(BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("roberts_collection", blockId)));
    }

    // Transparent when owned, half dark when unmarked, very dark when never obtained.
    private static int shade(String figureId) {
        if (RCCatalogClientState.owns(figureId)) return 0;
        return RCCatalogClientState.discovered(figureId) ? 0x70000000 : 0xC0000000;
    }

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

    private static void renderIcon(GuiGraphics graphics, ItemStack stack, int x, int y, int size, int shade) {
        float scale = size / 16.0F;
        graphics.pose().pushPose();
        graphics.pose().translate(x, y, 0);
        graphics.pose().scale(scale, scale, 1.0F);
        graphics.renderItem(stack, 0, 0);
        graphics.pose().popPose();
        if (shade != 0) {
            graphics.pose().pushPose();
            graphics.pose().translate(0, 0, 200);
            graphics.fill(x, y, x + size, y + size, shade);
            graphics.pose().popPose();
        }
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
