/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komponen;

import java.awt.*;
import javax.swing.*;
import javax.swing.plaf.PanelUI;
import com.formdev.flatlaf.FlatClientProperties;

/**
 *
 * @author Sirdzat
 */
public class komponenCustom {

    // =====================================
    // PANEL LENGKUNG + GARIS BORDER
    // =====================================
    public static void panelLengkungGaris(JPanel p) {

        p.setOpaque(false);

        p.setBorder(
                BorderFactory.createEmptyBorder(1, 1, 1, 1)
        );

        p.setUI(new PanelUI() {
            @Override
            public void paint(Graphics g, JComponent c) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                int arc = 20;

                // Background panel
                g2.setColor(c.getBackground());
                g2.fillRoundRect(
                        0, 0,
                        c.getWidth() - 1,
                        c.getHeight() - 1,
                        arc, arc
                );

                // Border panel
                g2.setColor(new Color(210, 185, 195));
                g2.setStroke(new BasicStroke(1.2f));

                g2.drawRoundRect(
                        0, 0,
                        c.getWidth() - 1,
                        c.getHeight() - 1,
                        arc, arc
                );

                g2.dispose();
            }
        });

        p.repaint();
    }

    // =====================================
    // PANEL LENGKUNG TANPA BORDER
    // =====================================
    public static void panelLengkung(JPanel p) {

        p.setBorder(
                BorderFactory.createEmptyBorder(0, 0, 0, 0)
        );

        p.setUI(new PanelUI() {
            @Override
            public void paint(Graphics g, JComponent c) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(c.getBackground());

                g2.fillRoundRect(
                        0, 0,
                        c.getWidth(),
                        c.getHeight(),
                        20, 20
                );

                g2.dispose();

                super.paint(g, c);
            }
        });

        p.setOpaque(false);
        p.repaint();
    }

    // =====================================
    // PANEL GARIS
    // =====================================
    public static void panelGaris(JPanel p) {

        p.setOpaque(false);

        p.setBorder(BorderFactory.createEmptyBorder());

        p.setUI(new PanelUI() {
            @Override
            public void paint(Graphics g, JComponent c) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setColor(new Color(210, 185, 195));
                g2.setStroke(new BasicStroke(1.2f));

                int y = c.getHeight() / 2;

                g2.drawLine(
                        0, y,
                        c.getWidth(), y
                );

                g2.dispose();
            }
        });

        p.repaint();
    }

    // =====================================
    // KOMPONEN LENGKUNG FLATLAF
    // =====================================
    public static void lengkungKomponen(
            JTextField... fields
    ) {
        for (JTextField field : fields) {
            field.putClientProperty(
                    FlatClientProperties.STYLE,
                    "arc: 20"
            );
        }
    }

    public static void lengkungButton(
            JButton... buttons
    ) {
        for (JButton button : buttons) {
            button.putClientProperty(
                    FlatClientProperties.STYLE,
                    "arc: 20"
            );
        }
    }

    public static void lengkungComboBox(
            JComboBox<?>... combos
    ) {
        for (JComboBox<?> combo : combos) {
            combo.putClientProperty(
                    FlatClientProperties.STYLE,
                    "arc: 20"
            );
        }
    }

    public static void lengkungScrollPane(
            JScrollPane... panes
    ) {
        for (JScrollPane pane : panes) {
            pane.putClientProperty(
                    FlatClientProperties.STYLE,
                    "arc: 20"
            );
        }
    }
}
