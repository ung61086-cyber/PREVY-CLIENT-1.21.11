package com.prevy.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.LinkedHashMap;
import java.util.Map;

public final class PrevyScreen extends Screen {
    private static final int CYAN = 0xFF26D9EA;
    private static final int WHITE = 0xFFF1F7FF;
    private static final int MUTED = 0xFF9AAEC4;
    private static final int PANEL = 0xF20A1421;
    private static final int BORDER = 0xFF1B5261;
    private static final String[] TABS = {"Combat", "Anchor", "Crystal", "Visual", "Player", "Settings"};
    private final Map<String, Boolean> toggles = new LinkedHashMap<>();
    private int tab = 0;
    private int skyPreset = 0;
    private int panelX, panelY, panelW, panelH;

    public PrevyScreen() {
        super(Component.literal("PREVY.VI"));
        toggles.put("CPS Counter", true);
        toggles.put("Combo Trainer", false);
        toggles.put("Hit Timing Trainer", false);
        toggles.put("Anchor Practice", true);
        toggles.put("Glowstone Counter", true);
        toggles.put("Pearl Catch Reminder", false);
        toggles.put("Crystal Practice", false);
        toggles.put("Obsidian Placement Guide", false);
        toggles.put("Totem Counter", true);
        toggles.put("ESP (practice dummies)", false);
        toggles.put("Fullbright", false);
        toggles.put("HUD", true);
        toggles.put("Keystrokes", true);
        toggles.put("Armor HUD", true);
        toggles.put("Compact layout", true);
        toggles.put("Show FPS / Ping", true);
    }

    @Override
    protected void init() {
        panelW = Math.min(900, width - 24);
        panelH = Math.min(510, height - 24);
        panelX = (width - panelW) / 2;
        panelY = (height - panelH) / 2;
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        g.fill(0, 0, width, height, 0x9902070D);
        g.fill(panelX, panelY, panelX + panelW, panelY + panelH, PANEL);
        g.fill(panelX, panelY, panelX + panelW, panelY + 3, CYAN);
        outline(g, panelX, panelY, panelW, panelH, BORDER);

        int compact = panelW < 620 ? 1 : 0;
        int sidebarW = compact == 1 ? 92 : 150;
        g.fill(panelX + 1, panelY + 3, panelX + sidebarW, panelY + panelH - 1, 0xCC07111D);
        g.drawString(font, "♛ PREVY", panelX + 14, panelY + 15, WHITE, false);
        g.drawString(font, ".VI", panelX + 75, panelY + 15, CYAN, false);

        int navY = panelY + 54;
        for (int i = 0; i < TABS.length; i++) {
            int y = navY + i * 39;
            boolean active = tab == i;
            if (active) g.fill(panelX + 7, y - 5, panelX + sidebarW - 7, y + 25, 0xCC073442);
            g.drawString(font, TABS[i], panelX + 15, y + 3, active ? CYAN : MUTED, false);
        }
        g.drawString(font, "v1.0.0", panelX + 15, panelY + panelH - 24, CYAN, false);

        int contentX = panelX + sidebarW + 14;
        int contentW = panelW - sidebarW - 28;
        g.drawString(font, "PREVY.VI  /  " + TABS[tab].toUpperCase(), contentX, panelY + 17, CYAN, false);
        g.drawString(font, "Minecraft Java 1.21.11  •  Fabric", contentX, panelY + 33, MUTED, false);

        if (tab == 0) renderRows(g, contentX, panelY + 64, contentW,
                "PRACTICE TOOLS", new String[]{"CPS Counter", "Combo Trainer", "Hit Timing Trainer"},
                new String[]{"Đếm click mỗi giây", "Luyện chuỗi combo trong thế giới riêng", "Nhắc nhịp thao tác; không tự đánh"});
        else if (tab == 1) renderRows(g, contentX, panelY + 64, contentW,
                "ANCHOR PRACTICE", new String[]{"Anchor Practice", "Glowstone Counter", "Pearl Catch Reminder"},
                new String[]{"Hướng dẫn luyện đặt Anchor thủ công", "Đếm Glowstone trong túi đồ", "Nhắc kiểm tra Pearl khi luyện tập"});
        else if (tab == 2) renderRows(g, contentX, panelY + 64, contentW,
                "CRYSTAL PRACTICE", new String[]{"Crystal Practice", "Obsidian Placement Guide", "Totem Counter"},
                new String[]{"Bảng luyện Crystal trong world riêng", "Gợi ý vị trí khối Obsidian", "Đếm Totem đang có"});
        else if (tab == 3) renderVisual(g, contentX, panelY + 64, contentW);
        else if (tab == 4) renderRows(g, contentX, panelY + 64, contentW,
                "PLAYER HUD", new String[]{"HUD", "Keystrokes", "Armor HUD", "Show FPS / Ping"},
                new String[]{"Hiện bảng thông tin", "Hiện phím di chuyển", "Hiện độ bền giáp", "Hiện FPS và ping nếu có"});
        else renderRows(g, contentX, panelY + 64, contentW,
                "CLIENT SETTINGS", new String[]{"Compact layout", "Show FPS / Ping"},
                new String[]{"Tối ưu bố cục màn hình nhỏ", "Bật thông tin hiệu năng"});

        int footerY = panelY + panelH - 42;
        g.fill(panelX + 12, footerY, panelX + panelW - 12, footerY + 1, 0x553A6470);
        g.drawString(font, "RIGHT SHIFT  •  ẨN / HIỆN MENU", panelX + 22, footerY + 15, MUTED, false);
        g.drawString(font, "PREVY CLIENT", panelX + panelW - 120, footerY + 15, CYAN, false);
        super.render(g, mouseX, mouseY, delta);
    }

    private void renderRows(GuiGraphics g, int x, int y, int w, String heading, String[] names, String[] descriptions) {
        g.drawString(font, heading, x, y, WHITE, false);
        int rowY = y + 28;
        int rowH = Math.min(68, Math.max(49, (panelH - 150) / Math.max(1, names.length)));
        for (int i = 0; i < names.length; i++) {
            int top = rowY + i * rowH;
            g.fill(x, top, x + w, top + rowH - 5, 0xAA101E2D);
            g.drawString(font, names[i], x + 12, top + 9, WHITE, false);
            g.drawString(font, descriptions[i], x + 12, top + 25, MUTED, false);
            boolean on = toggles.getOrDefault(names[i], false);
            int bx = x + w - 58;
            int by = top + 15;
            g.fill(bx, by, bx + 42, by + 20, on ? 0xFF12BFD4 : 0xFF344352);
            g.fill(on ? bx + 23 : bx + 3, by + 3, on ? bx + 39 : bx + 19, by + 17, WHITE);
        }
    }

    private void renderVisual(GuiGraphics g, int x, int y, int w) {
        g.drawString(font, "SKY SHADERS / VISUAL", x, y, WHITE, false);
        String[] presets = {"Aurora", "Galaxy", "Black"};
        int cardY = y + 32;
        int cardW = Math.min(150, (w - 20) / 3);
        for (int i = 0; i < presets.length; i++) {
            int cx = x + i * (cardW + 8);
            g.fill(cx, cardY, cx + cardW, cardY + 54, skyPreset == i ? 0xFF075366 : 0xFF142131);
            outline(g, cx, cardY, cardW, 54, skyPreset == i ? CYAN : BORDER);
            g.drawCenteredString(font, presets[i], cx + cardW / 2, cardY + 21, WHITE);
        }
        renderRows(g, x, cardY + 72, w, "VISUAL OPTIONS",
                new String[]{"ESP (practice dummies)", "Fullbright", "HUD"},
                new String[]{"Chỉ đánh dấu hình nộm trong world riêng", "Tăng độ sáng giao diện", "Hiện HUD"});
    }

    private static void outline(GuiGraphics g, int x, int y, int w, int h, int color) {
        g.fill(x, y, x + w, y + 1, color);
        g.fill(x, y + h - 1, x + w, y + h, color);
        g.fill(x, y, x + 1, y + h, color);
        g.fill(x + w - 1, y, x + w, y + h, color);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);
        int sidebarW = panelW < 620 ? 92 : 150;
        int navY = panelY + 54;
        if (mouseX >= panelX && mouseX < panelX + sidebarW && mouseY >= navY - 5 && mouseY < navY + TABS.length * 39) {
            tab = Math.max(0, Math.min(TABS.length - 1, (int) ((mouseY - (navY - 5)) / 39)));
            return true;
        }
        int x = panelX + sidebarW + 14;
        int w = panelW - sidebarW - 28;
        int y = panelY + 64;
        String[] rows = switch (tab) {
            case 0 -> new String[]{"CPS Counter", "Combo Trainer", "Hit Timing Trainer"};
            case 1 -> new String[]{"Anchor Practice", "Glowstone Counter", "Pearl Catch Reminder"};
            case 2 -> new String[]{"Crystal Practice", "Obsidian Placement Guide", "Totem Counter"};
            case 3 -> new String[]{"ESP (practice dummies)", "Fullbright", "HUD"};
            case 4 -> new String[]{"HUD", "Keystrokes", "Armor HUD", "Show FPS / Ping"};
            default -> new String[]{"Compact layout", "Show FPS / Ping"};
        };
        if (tab == 3 && mouseY >= y + 32 && mouseY <= y + 86) {
            int cardW = Math.min(150, (w - 20) / 3);
            skyPreset = Math.max(0, Math.min(2, (int) ((mouseX - x) / (cardW + 8))));
            return true;
        }
        int listY = tab == 3 ? y + 32 + 72 + 28 : y + 28;
        int rowH = Math.min(68, Math.max(49, (panelH - 150) / Math.max(1, rows.length)));
        for (int i = 0; i < rows.length; i++) {
            int top = listY + i * rowH;
            if (mouseX >= x && mouseX <= x + w && mouseY >= top && mouseY <= top + rowH - 5) {
                toggles.put(rows[i], !toggles.getOrDefault(rows[i], false));
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean isPauseScreen() { return false; }

    @Override
    public void onClose() { Minecraft.getInstance().setScreen(null); }
}
