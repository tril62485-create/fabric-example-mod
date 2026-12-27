package com.example;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MenuScreen extends Screen {
	private static final int PANEL_W = 200;
	private static final int PANEL_H = 116;
	private static final int BUTTON_W = 120;
	private static final int BUTTON_H = 22;

	public MenuScreen() {
		super(Component.literal("TestClient"));
	}

	private int panelX() {
		return (width - PANEL_W) / 2;
	}

	private int panelY() {
		return (height - PANEL_H) / 2;
	}

	private int buttonX() {
		return (width - BUTTON_W) / 2;
	}

	private int buttonY() {
		return panelY() + PANEL_H - BUTTON_H - 16;
	}

	@Override
	protected void init() {
		// Nut vo hinh: chi nhan bam, phan hinh anh tu ve trong render()
		addWidget(Button.builder(Component.literal("Đóng"), button -> onClose())
				.bounds(buttonX(), buttonY(), BUTTON_W, BUTTON_H)
				.build());
	}

	@Override
	public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
		super.render(g, mouseX, mouseY, delta);

		int x = panelX();
		int y = panelY();

		// Bong do
		roundRect(g, x - 3, y - 1, PANEL_W + 6, PANEL_H + 7, 13, 0x18000000, 0x18000000);
		roundRect(g, x - 1, y + 1, PANEL_W + 2, PANEL_H + 3, 11, 0x20000000, 0x20000000);

		// Tam kinh va vien sang
		roundRect(g, x, y, PANEL_W, PANEL_H, 10, 0x50FFFFFF, 0x20AFC8FF);
		roundBorder(g, x, y, PANEL_W, PANEL_H, 10, 0x80FFFFFF);
		g.fill(x + 12, y + 1, x + PANEL_W - 12, y + 2, 0x60FFFFFF);

		g.drawCenteredString(font, title, width / 2, y + 16, 0xFFFFFFFF);
		g.fill(width / 2 - 24, y + 30, width / 2 + 24, y + 31, 0xFF7FD4FF);
		g.drawCenteredString(font, Component.literal("Menu trống - không có module"),
				width / 2, y + 42, 0xFFD8E4F0);

		int bx = buttonX();
		int by = buttonY();
		boolean hover = mouseX >= bx && mouseX < bx + BUTTON_W
				&& mouseY >= by && mouseY < by + BUTTON_H;

		roundRect(g, bx, by, BUTTON_W, BUTTON_H, 8,
				hover ? 0x90FFFFFF : 0x48FFFFFF,
				hover ? 0x607FD4FF : 0x20FFFFFF);
		roundBorder(g, bx, by, BUTTON_W, BUTTON_H, 8, hover ? 0xE0FFFFFF : 0x70FFFFFF);
		g.drawCenteredString(font, Component.literal("Đóng"),
				width / 2, by + (BUTTON_H - 8) / 2, 0xFFFFFFFF);
	}

	@Override
	public boolean isPauseScreen() {
		return false;
	}

	// So pixel thut vao o moi hang de tao goc bo tron
	private static int inset(int row, int h, int r) {
		int d = Math.min(row, h - 1 - row);
		if (d >= r) return 0;
		double dy = r - d - 0.5;
		return (int) Math.round(r - Math.sqrt(r * r - dy * dy));
	}

	private static void roundRect(GuiGraphics g, int x, int y, int w, int h, int r, int top, int bottom) {
		for (int row = 0; row < h; row++) {
			int in = inset(row, h, r);
			g.fill(x + in, y + row, x + w - in, y + row + 1, mix(top, bottom, (float) row / (h - 1)));
		}
	}

	private static void roundBorder(GuiGraphics g, int x, int y, int w, int h, int r, int color) {
		for (int row = 0; row < h; row++) {
			int in = inset(row, h, r);
			if (row == 0 || row == h - 1) {
				g.fill(x + in, y + row, x + w - in, y + row + 1, color);
				continue;
			}
			int outer = inset(row < h / 2 ? row - 1 : row + 1, h, r);
			int len = Math.max(1, outer - in);
			g.fill(x + in, y + row, x + in + len, y + row + 1, color);
			g.fill(x + w - in - len, y + row, x + w - in, y + row + 1, color);
		}
	}

	// Tron 2 mau ARGB
	private static int mix(int a, int b, float t) {
		int result = 0;
		for (int shift = 0; shift <= 24; shift += 8) {
			int from = (a >>> shift) & 0xFF;
			int to = (b >>> shift) & 0xFF;
			result |= Math.round(from + (to - from) * t) << shift;
		}
		return result;
	}
}
