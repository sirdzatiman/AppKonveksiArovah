/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komponen;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.util.Arrays;
import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

/**
 *
 * @author NADIRA
 */
public class komponenTabel {

    private komponenTabel() {
    }
    private static final int TINGGI_BARIS = 42;
    private static final Color PINK_MUDA = new Color(252, 228, 236);

    public static void gaya(JTable tabel, JScrollPane scroll) {
        gaya(tabel, scroll, 0, 1);
    }

    public static void gaya(JTable tabel, JScrollPane scroll, int... kolomKiri) {
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setRowHeight(TINGGI_BARIS);
        tabel.setShowGrid(false);
        tabel.setIntercellSpacing(new Dimension(0, 0));
        tabel.setFont(new Font("Poppins", Font.PLAIN, 14));
        
        tabel.setSelectionBackground(PINK_MUDA);
        tabel.setSelectionForeground(Color.BLACK);

        JTableHeader kepala = tabel.getTableHeader();
        kepala.setReorderingAllowed(false);
        kepala.setFont(new Font("Poppins SemiBold", Font.PLAIN, 14));
        kepala.setBackground(new Color(252, 228, 236));
        kepala.setPreferredSize(new Dimension(kepala.getPreferredSize().width, TINGGI_BARIS));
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
    }

    public static DefaultTableModel modelBaru(String... kolom) {
        return new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int baris, int kolom) {
                return false;
            }
        };
    }

    public static void isi(JTable tabel, String[] kolom, List<Object[]> data, int... kolomTersembunyi) {
        DefaultTableModel model = modelBaru(kolom);
        for (Object[] baris : data) {
            model.addRow(baris);
        }
        tabel.setModel(model);
        sembunyikan(tabel, kolomTersembunyi);
    }

    public static void sembunyikan(JTable tabel, int... kolom) {
        int[] urut = kolom.clone();
        Arrays.sort(urut);
        // dihapus dari belakang supaya nomor kolom lain tidak bergeser
        for (int i = urut.length - 1; i >= 0; i--) {
            tabel.removeColumn(tabel.getColumnModel().getColumn(urut[i]));
        }
    }

    public static void lebar(JTable tabel, int kolom, int lebar) {
        tabel.getColumnModel().getColumn(kolom).setMaxWidth(lebar);
        tabel.getColumnModel().getColumn(kolom).setPreferredWidth(lebar);
    }

    public static int barisTerpilih(JTable tabel) {
        int baris = tabel.getSelectedRow();
        return baris < 0 ? -1 : tabel.convertRowIndexToModel(baris);
    }

    public static String nilai(JTable tabel, int baris, int kolom) {
        Object isi = tabel.getModel().getValueAt(baris, kolom);
        return isi == null ? "" : isi.toString();
    }
}
        
    
    

