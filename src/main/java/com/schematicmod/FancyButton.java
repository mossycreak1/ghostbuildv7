package com.schematicmod;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;

/**
 * Flat dark button with a teal accent. Vanilla draws its own button sprite first and then calls drawIcon,
 * so we paint over the whole sprite with our own colors and draw the label ourselves.
 */
public final class FancyButton extends ButtonWidget {
	private final int style; // 0 normal, 1 primary, 2 selected list row

	public FancyButton(int x, int y, int w, int h, net.minecraft.text.Text msg, PressAction onPress, int style) {
		super(x, y, w, h, msg, onPress, DEFAULT_NARRATION_SUPPLIER);
		this.style = style;
	}

	@Override
	public void drawIcon(DrawContext c, int mouseX, int mouseY, float delta) {
		int x = getX(), y = getY(), w = getWidth(), h = getHeight();
		boolean hov = isHovered() && active;
		int bg, edge;
		int base = Theme.button(), accent = Theme.accent();
		if (!active) { bg = Theme.mix(base, Theme.panel(), 0.5f); edge = base; }
		else if (style == 1) { bg = Theme.mix(base, accent, hov ? 0.55f : 0.4f); edge = accent; }
		else if (style == 2) { bg = Theme.mix(base, accent, hov ? 0.3f : 0.2f); edge = accent; }
		else { bg = hov ? Theme.mix(base, Theme.text(), 0.1f) : base; edge = hov ? accent : Theme.edge(); }
		c.fill(x, y, x + w, y + h, edge);
		c.fill(x + 1, y + 1, x + w - 1, y + h - 1, bg);
		if (style == 2) c.fill(x + 1, y + 1, x + 3, y + h - 1, accent);
		var tr = MinecraftClient.getInstance().textRenderer;
		int color = active ? Theme.text() : Theme.dimText();
		c.drawCenteredTextWithShadow(tr, getMessage(), x + w / 2 + (style == 2 ? 2 : 0), y + (h - 8) / 2, color);
	}
}
