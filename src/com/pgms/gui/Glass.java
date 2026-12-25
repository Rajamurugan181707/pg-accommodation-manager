package com.pgms.gui;

import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.Paint;

/** The glass look for cards: a soft sheen on the upper half and a lit top edge. */
final class Glass {

    private Glass() {
    }

    static void sheen(Graphics2D g, int w, int h, int arc) {
        Paint old = g.getPaint();
        int half = Math.max(1, h / 2);
        g.setPaint(new GradientPaint(0, 0, new Color(255, 255, 255, 26), 0, half, new Color(255, 255, 255, 0)));
        g.fillRoundRect(1, 1, w - 2, half, arc, arc);
        g.setColor(new Color(255, 255, 255, 60));
        g.drawLine(arc / 2, 1, w - arc / 2, 1);
        g.setPaint(old);
    }
}
