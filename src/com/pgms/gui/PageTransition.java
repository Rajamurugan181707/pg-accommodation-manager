package com.pgms.gui;

import javax.swing.JComponent;
import javax.swing.JLayer;
import javax.swing.Timer;
import javax.swing.plaf.LayerUI;
import java.awt.AlphaComposite;
import java.awt.Graphics;
import java.awt.Graphics2D;

/** Page change: the new page comes forward from slightly behind, rising and fading in. */
class PageTransition extends LayerUI<JComponent> {

    private static final long serialVersionUID = 1L;
    private static final long NANOS = 320_000_000L;
    private long start = System.nanoTime() - NANOS;
    private JLayer<?> layer;
    private final Timer timer = new Timer(15, e -> {
        if (progress() >= 1) {
            ((Timer) e.getSource()).stop();
        }
        layer.repaint();
    });

    /** Restart the animation on the layer this UI is installed on. */
    void play(JLayer<?> target) {
        layer = target;
        start = System.nanoTime();
        timer.restart();
    }

    private float progress() {
        return Math.min(1f, (System.nanoTime() - start) / (float) NANOS);
    }

    @Override
    public void paint(Graphics g0, JComponent c) {
        float t = progress();
        if (t >= 1) {
            super.paint(g0, c);
            return;
        }
        float eased = 1 - (1 - t) * (1 - t) * (1 - t);
        double scale = 0.94 + 0.06 * eased;
        Graphics2D g = (Graphics2D) g0.create();
        g.translate(c.getWidth() / 2.0, c.getHeight() / 2.0 + 28 * (1 - eased));
        g.scale(scale, scale);
        g.translate(-c.getWidth() / 2.0, -c.getHeight() / 2.0);
        g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, eased));
        super.paint(g, c);
        g.dispose();
    }
}
