/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komponen;

import java.awt.*;
import javax.swing.*;
import javax.swing.plaf.PanelUI;
import com.formdev.flatlaf.FlatClientProperties;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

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
    
    public static final Color PINK = new Color(223, 82, 127);
    public static final Color PINK_MUDA = new Color(252, 244, 246);
    public static final Color PINK_HEADER = new Color(252, 228, 236);
    public static final Color GARIS = new Color(210, 185, 195);
    
    public static void lengkung(JComponent... komponen) {
        for (JComponent c : komponen) {
            c.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        }
    }

    // =====================================
    // TOMBOL UTAMA: latar pink, tulisan putih (contoh: Simpan)
    // =====================================
    public static void tombolPink(JButton... tombol) {
        for (JButton b : tombol) {
            b.setBackground(PINK);
            b.setForeground(Color.WHITE);
            b.setFont(new Font("Poppins", Font.BOLD, 16));
            b.setCursor(new Cursor(Cursor.HAND_CURSOR));
            lengkung(b);
        }
    }
    
    public static void tombolOutline(JButton... tombol) {
        for (JButton b : tombol) {
            b.setForeground(PINK);
            b.setFont(new Font("Poppins", Font.BOLD, 16));
            b.setCursor(new Cursor(Cursor.HAND_CURSOR));
            lengkung(b);
        }
    }
    
    public static void pilihan(JToggleButton... tombol) {
        for (JToggleButton b : tombol) {
            b.setBackground(PINK_MUDA);
            b.setCursor(new Cursor(Cursor.HAND_CURSOR));
            b.putClientProperty(FlatClientProperties.STYLE,
                    "arc: 20; selectedBackground: #DF527F; selectedForeground: #FFFFFF");
        }
    }
    
    public static void placeholder(JTextField kolom, String teks) {
        kolom.setText("");
        kolom.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, teks);
        kolom.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, teks);
        
    }
    
    public static void tabel(JTable tabel, JScrollPane scroll, int... kolomKiri) {
        tabel.setRowHeight(42);
        tabel.setShowGrid(false);
        tabel.setIntercellSpacing(new Dimension(0, 0));
        tabel.setFont(new Font("Poppins", Font.PLAIN, 14));
        tabel.setSelectionBackground(PINK_HEADER);
        tabel.setSelectionForeground(Color.BLACK);
        tabel.setFillsViewportHeight(true);
        tabel.getTableHeader().setReorderingAllowed(false);

        JTableHeader kepala = tabel.getTableHeader();
        kepala.setFont(new Font("Poppins SemiBold", Font.PLAIN, 14));
        kepala.setBackground(PINK_HEADER);
        kepala.setPreferredSize(new Dimension(kepala.getPreferredSize().width, 42));
        if (kepala.getDefaultRenderer() instanceof DefaultTableCellRenderer) {
            ((DefaultTableCellRenderer) kepala.getDefaultRenderer())
                    .setHorizontalAlignment(SwingConstants.CENTER);
        }
        
        DefaultTableCellRenderer isi = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object nilai,
                    boolean dipilih, boolean fokus, int baris, int kolom) {
                super.getTableCellRendererComponent(t, nilai, dipilih, fokus, baris, kolom);
                boolean kiri = false;
                for (int k : kolomKiri) {
                    if (k == kolom) {
                        kiri = true;
                    }
                }
                setHorizontalAlignment(kiri ? SwingConstants.LEFT : SwingConstants.CENTER);
                return this;
            }
        };
        tabel.setDefaultRenderer(Object.class, isi);
        tabel.setDefaultRenderer(Number.class, isi);

        if (scroll != null) {
            scroll.getViewport().setBackground(Color.WHITE);
            scroll.setBorder(BorderFactory.createLineBorder(GARIS));
        }
    }
  
}
