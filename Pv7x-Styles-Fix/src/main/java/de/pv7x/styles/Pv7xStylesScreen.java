package de.pv7x.styles;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.awt.Desktop;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Pv7xStylesScreen extends Screen {
    private static final int BG = 0xE8101724;
    private static final int PANEL = 0xE91A2637;
    private static final int PANEL2 = 0xE9233145;
    private static final int BLUE = 0xFF55A8E8;
    private static final int TEXT = 0xFFF0F5FC;
    private static final int MUTED = 0xFF9EADBF;
    private String category = "Totems";
    private String search = "";
    private String selected = "Standard";
    private boolean enabled = true;
    private boolean searchFocused = false;
    private int scroll = 0;
    private final List<String> entries = new ArrayList<>();

    public Pv7xStylesScreen() {
        super(Text.literal("Pv7x Styles"));
        refreshEntries();
    }

    private void refreshEntries() {
        entries.clear();
        if (category.equals("Texturpakete")) {
            try {
                Path dir = MinecraftClient.getInstance().runDirectory.toPath().resolve("resourcepacks");
                Files.createDirectories(dir);
                try (var stream = Files.list(dir)) {
                    stream.filter(p -> p.toString().toLowerCase(Locale.ROOT).endsWith(".zip") || Files.isDirectory(p))
                            .forEach(p -> entries.add(p.getFileName().toString()));
                }
            } catch (Exception ignored) {}
            if (entries.isEmpty()) entries.add("Noch keine Texturpakete gefunden");
        } else if (category.equals("Sounds")) {
            for (int i = 1; i <= 18; i++) entries.add("Sound Pack " + i);
        } else if (category.equals("Partikel")) {
            for (int i = 1; i <= 18; i++) entries.add("Partikel Pack " + i);
        } else if (category.equals("Capes")) {
            entries.add("Standard"); entries.add("Pv7x Cape (Platzhalter)");
        } else {
            for (int i = 1; i <= 24; i++) entries.add(category + " Style " + i);
            entries.add(0, "Standard");
        }
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        int w = width, h = height;
        ctx.fill(0, 0, w, h, 0x99000000);
        int left = Math.max(12, (w - 900) / 2), top = Math.max(12, (h - 510) / 2);
        int right = Math.min(w - 12, left + 900), bottom = Math.min(h - 12, top + 510);
        ctx.fill(left, top, right, bottom, BG);
        ctx.fill(left, top, right, top + 42, 0xFF111B2A);
        ctx.fill(left + 12, top + 10, left + 34, top + 32, BLUE);
        ctx.drawText(textRenderer, "P", left + 19, top + 16, 0xFF081522, false);
        ctx.drawText(textRenderer, "Pv7x Styles", left + 43, top + 15, TEXT, false);
        ctx.drawText(textRenderer, "COSMETICS", left + 160, top + 17, MUTED, false);
        ctx.drawText(textRenderer, "Rechts-Strg: Menü schließen", right - 190, top + 17, MUTED, false);

        int sideX = left + 12, sideY = top + 55, sideW = 145;
        ctx.fill(sideX, sideY, sideX + sideW, bottom - 12, PANEL);
        String[] cats = {"Totems", "Sounds", "Partikel", "Capes", "Texturpakete"};
        for (int i = 0; i < cats.length; i++) {
            int y = sideY + 10 + i * 34;
            boolean active = category.equals(cats[i]);
            if (active) ctx.fill(sideX + 6, y - 5, sideX + sideW - 6, y + 23, 0xFF294766);
            ctx.drawText(textRenderer, cats[i], sideX + 16, y + 3, active ? TEXT : MUTED, false);
        }

        int contentX = sideX + sideW + 12;
        int contentW = right - contentX - 205;
        ctx.drawText(textRenderer, category.toUpperCase(Locale.ROOT), contentX + 4, sideY + 2, TEXT, false);
        ctx.fill(contentX + contentW - 154, sideY - 4, contentX + contentW, sideY + 22, PANEL2);
        ctx.drawText(textRenderer, "Suchen: " + search + (searchFocused ? "|" : ""), contentX + contentW - 146, sideY + 4, MUTED, false);

        int gridY = sideY + 34;
        int cellW = 91, cellH = 88, gap = 7;
        int cols = Math.max(1, (contentW - 8) / (cellW + gap));
        List<String> filtered = entries.stream().filter(s -> s.toLowerCase(Locale.ROOT).contains(search.toLowerCase(Locale.ROOT))).toList();
        for (int i = 0; i < filtered.size(); i++) {
            int row = i / cols, col = i % cols;
            int x = contentX + 4 + col * (cellW + gap);
            int y = gridY + row * (cellH + gap) - scroll;
            if (y + cellH < gridY || y > bottom - 20) continue;
            boolean active = filtered.get(i).equals(selected);
            ctx.fill(x, y, x + cellW, y + cellH, active ? 0xFF294766 : PANEL2);
            int borderColor = active ? BLUE : 0xFF34445A;
            ctx.fill(x, y, x + cellW, y + 1, borderColor);
            ctx.fill(x, y + cellH - 1, x + cellW, y + cellH, borderColor);
            ctx.fill(x, y, x + 1, y + cellH, borderColor);
            ctx.fill(x + cellW - 1, y, x + cellW, y + cellH, borderColor);
            ctx.drawText(textRenderer, shortName(filtered.get(i)), x + 7, y + 9, TEXT, false);
            ctx.drawText(textRenderer, active ? "AUSGEWÄHLT" : "Ansehen", x + 7, y + 67, active ? 0xFF83D6A4 : MUTED, false);
            ctx.fill(x + 29, y + 29, x + 61, y + 59, 0xFF344B62);
            ctx.drawText(textRenderer, category.equals("Texturpakete") ? "ZIP" : "✦", x + 39, y + 39, BLUE, false);
        }

        int previewX = right - 195;
        ctx.fill(previewX, sideY, right - 12, bottom - 12, PANEL);
        ctx.drawText(textRenderer, "AUSGEWÄHLT", previewX + 12, sideY + 10, MUTED, false);
        ctx.fill(previewX + 12, sideY + 35, right - 24, sideY + 150, PANEL2);
        ctx.drawText(textRenderer, "✦", previewX + 76, sideY + 78, BLUE, false);
        ctx.drawText(textRenderer, selected, previewX + 12, sideY + 164, TEXT, false);
        ctx.drawText(textRenderer, enabled ? "Status: Aktiviert" : "Status: Deaktiviert", previewX + 12, sideY + 184, enabled ? 0xFF83D6A4 : MUTED, false);
        button(ctx, previewX + 12, bottom - 94, 159, 27, "Auswahl zurücksetzen");
        button(ctx, previewX + 12, bottom - 60, 159, 27, enabled ? "Deaktivieren" : "Aktivieren");
        if (category.equals("Texturpakete")) {
            button(ctx, previewX + 12, bottom - 128, 159, 27, "Explorer öffnen");
        }
        super.render(ctx, mouseX, mouseY, delta);
    }

    private String shortName(String s) {
        return s.length() > 15 ? s.substring(0, 13) + "…" : s;
    }

    private void button(DrawContext ctx, int x, int y, int w, int h, String label) {
        ctx.fill(x, y, x + w, y + h, PANEL2);
        int borderColor = 0xFF40536A;
        ctx.fill(x, y, x + w, y + 1, borderColor);
        ctx.fill(x, y + h - 1, x + w, y + h, borderColor);
        ctx.fill(x, y, x + 1, y + h, borderColor);
        ctx.fill(x + w - 1, y, x + w, y + h, borderColor);
        ctx.drawText(textRenderer, label, x + (w - textRenderer.getWidth(label)) / 2, y + 9, TEXT, true);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int left = Math.max(12, (width - 900) / 2), top = Math.max(12, (height - 510) / 2);
        int right = Math.min(width - 12, left + 900), bottom = Math.min(height - 12, top + 510);
        int sideX = left + 12, sideY = top + 55, sideW = 145;
        String[] cats = {"Totems", "Sounds", "Partikel", "Capes", "Texturpakete"};
        for (int i = 0; i < cats.length; i++) {
            int y = sideY + 10 + i * 34;
            if (mouseX >= sideX && mouseX <= sideX + sideW && mouseY >= y - 5 && mouseY <= y + 23) {
                category = cats[i]; scroll = 0; refreshEntries(); return true;
            }
        }
        int previewX = right - 195;
        if (category.equals("Texturpakete") && mouseX >= previewX + 12 && mouseX <= right - 24 &&
                mouseY >= bottom - 128 && mouseY <= bottom - 101) {
            openResourcePackFolder(); return true;
        }
        if (mouseX >= previewX + 12 && mouseX <= previewX + 171 && mouseY >= bottom - 94 && mouseY <= bottom - 67) {
            selected = "Standard"; enabled = true; return true;
        }
        if (mouseX >= previewX + 12 && mouseX <= previewX + 171 && mouseY >= bottom - 60 && mouseY <= bottom - 33) {
            enabled = !enabled; return true;
        }
        int contentX = sideX + sideW + 12, contentW = right - contentX - 205;
        int gridY = sideY + 34, cellW = 91, cellH = 88, gap = 7;
        int cols = Math.max(1, (contentW - 8) / (cellW + gap));
        List<String> filtered = entries.stream().filter(s -> s.toLowerCase(Locale.ROOT).contains(search.toLowerCase(Locale.ROOT))).toList();
        for (int i = 0; i < filtered.size(); i++) {
            int x = contentX + 4 + (i % cols) * (cellW + gap);
            int y = gridY + (i / cols) * (cellH + gap) - scroll;
            if (mouseX >= x && mouseX <= x + cellW && mouseY >= y && mouseY <= y + cellH) {
                selected = filtered.get(i); return true;
            }
        }
        int searchX = contentX + contentW - 154;
        if (mouseX >= searchX && mouseX <= searchX + 154 && mouseY >= sideY - 4 && mouseY <= sideY + 22) {
            searchFocused = true; return true;
        }
        searchFocused = false;
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        scroll = Math.max(0, scroll - (int)(verticalAmount * 28));
        return true;
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        if (searchFocused && !Character.isISOControl(chr)) {
            search += chr; return true;
        }
        return super.charTyped(chr, modifiers);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (searchFocused) {
            if (keyCode == 256) { searchFocused = false; return true; }
            if (keyCode == 259 && !search.isEmpty()) { search = search.substring(0, search.length() - 1); return true; }
        }
        if (keyCode == 256) { close(); return true; }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    private void openResourcePackFolder() {
        try {
            Path folder = MinecraftClient.getInstance().runDirectory.toPath().resolve("resourcepacks");
            Files.createDirectories(folder);
            if (Desktop.isDesktopSupported()) Desktop.getDesktop().open(folder.toFile());
        } catch (Exception ignored) {}
    }

    @Override
    public boolean shouldPause() { return false; }
}
