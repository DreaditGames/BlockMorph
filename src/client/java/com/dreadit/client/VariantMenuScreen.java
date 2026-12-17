package com.dreadit.client;

import com.dreadit.MorphManager;
import com.dreadit.MorphPayload;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VariantMenuScreen extends Screen {
    private final Map<String, Integer> targetAmounts = new HashMap<>();
    private final List<IconEntry> iconEntries = new ArrayList<>();
    private int startX, startY, columns;
    private final int buttonSize = 24;
    private List<Item> allOptions;
    private Component titleText;
    private Component helperText;

    private record IconEntry(ItemStack stack, int x, int y, boolean canAfford, int displayQuantity) {}

    public VariantMenuScreen() {
        super(Component.literal("Variant Menu"));
    }

    @Override
    protected void init() {
        super.init();
        iconEntries.clear();

        if (this.minecraft == null || this.minecraft.player == null) return;
        ItemStack heldItem = this.minecraft.player.getMainHandItem();
        if (heldItem.isEmpty()) return;

        Item heldType = heldItem.getItem();
        Item baseBlock = MorphManager.getBaseBlock(heldType);

        allOptions = MorphManager.getFamily(baseBlock);
        allOptions.remove(heldType);
        allOptions.removeIf(option -> MorphManager.calculateCost(heldType, option) > 64);

        if (allOptions.isEmpty()) {
            this.onClose();
            return;
        }

        columns = Math.min(allOptions.size(), 7);
        int rows = (int) Math.ceil((double) allOptions.size() / columns);
        startX = (this.width / 2) - ((columns * buttonSize) / 2);
        startY = (this.height / 2) - ((rows * buttonSize) / 2);

        titleText = Component.literal("BlockMorph");
        helperText = Component.literal("Click: Target | Shift: Max | Scroll: Adjust Target");

        int heldCost = (heldType == baseBlock) ? 1 : MorphManager.getDef(baseBlock, heldType).baseCost;
        int heldYield = (heldType == baseBlock) ? 1 : MorphManager.getDef(baseBlock, heldType).variantYield;
        int maxBaseAvailable = (heldItem.getCount() / heldYield) * heldCost;

        for (int i = 0; i < allOptions.size(); i++) {
            Item option = allOptions.get(i);
            String optionId = BuiltInRegistries.ITEM.getKey(option).toString();
            ItemStack optionStack = new ItemStack(option);

            int targetCost = (option == baseBlock) ? 1 : MorphManager.getDef(baseBlock, option).baseCost;
            int absoluteMaxBatches = maxBaseAvailable / targetCost;
            boolean canAfford = absoluteMaxBatches > 0;

            targetAmounts.putIfAbsent(optionId, 1);

            int currentRequested = targetAmounts.get(optionId);
            int projectedYield = (option == baseBlock) ? 1 : MorphManager.getDef(baseBlock, option).variantYield;
            int displayQuantity = currentRequested * projectedYield;

            Component tooltipText = Component.literal(optionStack.getHoverName().getString() + " (Target: " + currentRequested + " batch)");

            int col = i % columns;
            int row = i / columns;
            int x = startX + (col * buttonSize);
            int y = startY + (row * buttonSize);

            Button optionButton = Button.builder(Component.empty(), button -> {
                        boolean isShift = InputConstants.isKeyDown(InputConstants.getKey("key.keyboard.left.shift").getValue()) ||
                                InputConstants.isKeyDown(InputConstants.getKey("key.keyboard.right.shift").getValue());

                        int payloadAmount = isShift ? -1 : targetAmounts.get(optionId);
                        ClientPlayNetworking.send(new MorphPayload(optionId, payloadAmount));
                        this.onClose();
                    })
                    .bounds(x, y, buttonSize, buttonSize)
                    .tooltip(Tooltip.create(tooltipText))
                    .build();

            optionButton.active = canAfford;
            this.addRenderableWidget(optionButton);

            iconEntries.add(new IconEntry(optionStack, x + 4, y + 4, canAfford, displayQuantity));
        }
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        super.extractRenderState(graphics);

        if (titleText != null) {
            graphics.centeredText(this.font, titleText, this.width / 2, startY - 30, 0xFFFFFFFF);
        }
        if (helperText != null) {
            graphics.centeredText(this.font, helperText, this.width / 2, startY - 15, 0xFFAAAAAA);
        }

        for (IconEntry entry : iconEntries) {
            graphics.fakeItem(entry.stack(), entry.x(), entry.y());

            if (entry.canAfford()) {
                graphics.itemDecorations(this.font, entry.stack(), entry.x(), entry.y(), String.valueOf(entry.displayQuantity()));
            } else {
                graphics.fill(entry.x(), entry.y(), entry.x() + 16, entry.y() + 16, 0x80333333);
            }
        }
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (allOptions == null || allOptions.isEmpty()) return false;

        // Calculate if the mouse is hovering over the grid area
        int col = (int) ((mouseX - startX) / buttonSize);
        int row = (int) ((mouseY - startY) / buttonSize);

        if (col >= 0 && col < columns && row >= 0) {
            int index = (row * columns) + col;

            if (index < allOptions.size() && mouseX >= startX && mouseX <= startX + (columns * buttonSize)) {
                Item hoveredOption = allOptions.get(index);
                String optionId = BuiltInRegistries.ITEM.getKey(hoveredOption).toString();

                if (this.minecraft != null && this.minecraft.player != null) {
                    ItemStack heldItem = this.minecraft.player.getMainHandItem();
                    Item heldType = heldItem.getItem();
                    Item baseBlock = MorphManager.getBaseBlock(heldType);

                    int heldCost = (heldType == baseBlock) ? 1 : MorphManager.getDef(baseBlock, heldType).baseCost;
                    int heldYield = (heldType == baseBlock) ? 1 : MorphManager.getDef(baseBlock, heldType).variantYield;
                    int maxBaseAvailable = (heldItem.getCount() / heldYield) * heldCost;

                    int targetCost = (hoveredOption == baseBlock) ? 1 : MorphManager.getDef(baseBlock, hoveredOption).baseCost;
                    int maxBatches = maxBaseAvailable / targetCost;

                    if (maxBatches > 0) {
                        int current = targetAmounts.getOrDefault(optionId, 1);
                        int adjustment = scrollY > 0 ? 1 : -1;
                        int nextAmount = Math.max(1, Math.min(current + adjustment, maxBatches));

                        targetAmounts.put(optionId, nextAmount);
                        this.clearWidgets();
                        this.init(); // Refresh UI to update badges and tooltips
                        return true;
                    }
                }
            }
        }
        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (event.key() == InputConstants.getKey("key.keyboard.v").getValue()) {
            if (this.minecraft == null || this.minecraft.player == null) return true;

            ItemStack heldItem = this.minecraft.player.getMainHandItem();
            if (heldItem.isEmpty()) {
                this.onClose();
                return true;
            }

            Item heldType = heldItem.getItem();
            Item baseBlock = MorphManager.getBaseBlock(heldType);

            if (heldType == baseBlock) {
                this.onClose();
            } else {
                String baseId = BuiltInRegistries.ITEM.getKey(baseBlock).toString();

                int lShift = InputConstants.getKey("key.keyboard.left.shift").getValue();
                int rShift = InputConstants.getKey("key.keyboard.right.shift").getValue();
                boolean isShift = InputConstants.isKeyDown(lShift) || InputConstants.isKeyDown(rShift);

                // Updated to send -1 for MAX, or 1 for single target
                int payloadAmount = isShift ? -1 : 1;
                ClientPlayNetworking.send(new MorphPayload(baseId, payloadAmount));

                this.onClose();
            }
            return true;
        }

        return super.keyPressed(event);
    }
}