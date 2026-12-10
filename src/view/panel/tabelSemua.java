/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view.panel;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JPanel;
import com.formdev.flatlaf.FlatClientProperties;
import java.awt.Frame;
import java.awt.Window;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import model.modelPesanan;
import model.modelTransaksi;
import view.popup.cetakPesanan;
import view.popup.editPesanan;
import view.popup.popupKonfirmasiHapus;

/**
 *
 * @author Sirdzat
 */
public class tabelSemua extends javax.swing.JPanel {

    /**
     * Creates new form tabelSemua
     */
    public tabelSemua() {
        initComponents();
        btnCetak.putClientProperty(
                FlatClientProperties.STYLE, "arc: 20"
        );
        btnEdit.putClientProperty(
                FlatClientProperties.STYLE, "arc: 20"
        );
        btnHapus.putClientProperty(
                FlatClientProperties.STYLE, "arc: 20"
        );
        panelLengkungGaris(pnlCari);
        panelLengkungGaris(pnlUtama);

        siapkanTabel();
    }

    void panelLengkungGaris(JPanel p) {
        p.setOpaque(false);

        p.setBorder(BorderFactory.createEmptyBorder(1, 1, 1, 1));

        p.setUI(new javax.swing.plaf.PanelUI() {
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

                // Garis border panel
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

    private static final String[] KOLOM = {"No. Pesanan", "Nama Pelanggan", "Tanggal",
        "Deadline", "Status", "Pembayaran"};

    private DefaultTableModel modelTabel;
    private final List<String> daftarId = new ArrayList<>(); // id_pesanan sejajar dengan baris tabel
    private final SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy", new Locale("id", "ID"));
    private String status = ""; // "" = semua, "proses", "selesai"
    private Timer tunda;

    private void siapkanTabel() {
        modelTabel = new DefaultTableModel(KOLOM, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        jTable1.setModel(modelTabel);
        jTable1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        jTable1.getTableHeader().setReorderingAllowed(false);
        jTable1.setRowHeight(42);
        jTable1.setShowGrid(false);
        jTable1.setIntercellSpacing(new java.awt.Dimension(0, 0));
        jTable1.setFont(new java.awt.Font("Poppins", 0, 14));

        javax.swing.table.JTableHeader header = jTable1.getTableHeader();
        header.setFont(new java.awt.Font("Poppins SemiBold", 0, 14));
        header.setBackground(new java.awt.Color(252, 228, 236));
        header.setPreferredSize(new java.awt.Dimension(header.getPreferredSize().width, 42));
        if (header.getDefaultRenderer() instanceof javax.swing.table.DefaultTableCellRenderer) {
            ((javax.swing.table.DefaultTableCellRenderer) header.getDefaultRenderer())
                    .setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        }

        javax.swing.table.DefaultTableCellRenderer tengah = new javax.swing.table.DefaultTableCellRenderer();
        tengah.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        for (int i = 2; i < KOLOM.length; i++) {
            jTable1.getColumnModel().getColumn(i).setCellRenderer(tengah);
        }

        // teks awal "Cari nama/no.pesanan" jadi placeholder agar tidak ikut dicari
        String awal = jTextField8.getText();
        if (!awal.isEmpty()) {
            jTextField8.setText("");
            jTextField8.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, awal);
        }

        // cari: tunggu 300 ms setelah selesai mengetik
        tunda = new Timer(300, e -> muat());
        tunda.setRepeats(false);
        jTextField8.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                tunda.restart();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                tunda.restart();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                tunda.restart();
            }
        });

        // data dimuat ulang setiap panel ini tampil (mis. setelah transaksi baru disimpan)
        jTable1.addHierarchyListener(e -> {
            if ((e.getChangeFlags() & java.awt.event.HierarchyEvent.SHOWING_CHANGED) != 0
                    && jTable1.isShowing()) {
                muat();
            }
        });

        aturTombolEdit();
    }

// dipanggil panelPesanan saat tombol filter diklik: "", "proses", atau "selesai"
    public void setStatus(String statusBaru) {
        status = statusBaru;
        aturTombolEdit();
        muat();
    }

// tombol pensil hanya tampil pada filter Proses
    private void aturTombolEdit() {
        btnEdit.setVisible("proses".equals(status));
    }

    public void muat() {
        List<modelPesanan> daftar = new modelPesanan().tampilsemua(status, jTextField8.getText());
        modelTabel.setRowCount(0);
        daftarId.clear();

        for (modelPesanan p : daftar) {
            modelTabel.addRow(new Object[]{
                p.getNoPesanan(),
                p.getNamaPelanggan(),
                format.format(p.getTanggalPesan()),
                format.format(p.getDeadline()),
                "selesai".equals(p.getStatusPesanan()) ? "Selesai" : "Proses",
                "lunas".equals(p.getStatusPembayaran()) ? "Lunas" : "DP"
            });
            daftarId.add(p.getIdPesanan());
        }
    }

// baris terpilih (indeks model), -1 jika belum ada yang dipilih
    private int barisTerpilih() {
        int baris = jTable1.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih pesanan pada tabel terlebih dahulu");
            return -1;
        }
        return jTable1.convertRowIndexToModel(baris);
    }

    private Frame frame() {
        Window w = SwingUtilities.getWindowAncestor(this);
        return w instanceof Frame ? (Frame) w : null;
    }

    private void cetak() {
        int baris = barisTerpilih();
        if (baris < 0) {
            return;
        }

        cetakPesanan popup = new cetakPesanan(frame(), true);
        popup.setIdPesanan(daftarId.get(baris));
        popup.setLocationRelativeTo(frame());
        popup.setVisible(true);

        muat();
    }

    private void edit() {
        int baris = barisTerpilih();
        if (baris < 0) {
            return;
        }

        editPesanan panel = new editPesanan();
        panel.setIdPesanan(daftarId.get(baris));

        javax.swing.JDialog dialog = new javax.swing.JDialog(frame(), "Edit Pesanan", true);
        dialog.setContentPane(panel);
        dialog.pack();
        dialog.setLocationRelativeTo(frame());
        dialog.setVisible(true);

        muat();
    }

    private void hapus() {
        int baris = barisTerpilih();
        if (baris < 0) {
            return;
        }
        String noPesanan = String.valueOf(modelTabel.getValueAt(baris, 0));

        popupKonfirmasiHapus popup = new popupKonfirmasiHapus(frame(), true);
        popup.setLocationRelativeTo(frame());
        popup.setVisible(true); // modal, berhenti di sini sampai popup ditutup
        if (!popup.isYa()) {
            return;
        }

        if (new modelTransaksi().hapusPesanan(daftarId.get(baris))) {
            JOptionPane.showMessageDialog(this, "Pesanan " + noPesanan + " berhasil dihapus");
        } else {
            JOptionPane.showMessageDialog(this, "Pesanan gagal dihapus, cek pesan di Output NetBeans");
        }
        muat();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel8 = new javax.swing.JPanel();
        pnlCari = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jTextField8 = new javax.swing.JTextField();
        btnEdit = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnCetak = new javax.swing.JButton();
        pnlUtama = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setLayout(new java.awt.BorderLayout());

        jPanel8.setBackground(new java.awt.Color(252, 244, 246));
        jPanel8.setPreferredSize(new java.awt.Dimension(966, 67));

        pnlCari.setBackground(new java.awt.Color(255, 255, 255));
        pnlCari.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        pnlCari.setPreferredSize(new java.awt.Dimension(373, 41));

        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icn cari.png"))); // NOI18N

        jTextField8.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        jTextField8.setText("Cari nama/no.pesanan");
        jTextField8.setBorder(null);
        jTextField8.setPreferredSize(new java.awt.Dimension(212, 27));
        jTextField8.addActionListener(this::jTextField8jTextField1ActionPerformed);

        javax.swing.GroupLayout pnlCariLayout = new javax.swing.GroupLayout(pnlCari);
        pnlCari.setLayout(pnlCariLayout);
        pnlCariLayout.setHorizontalGroup(
            pnlCariLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCariLayout.createSequentialGroup()
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextField8, javax.swing.GroupLayout.DEFAULT_SIZE, 325, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnlCariLayout.setVerticalGroup(
            pnlCariLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel10, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jTextField8, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        btnEdit.setBackground(new java.awt.Color(223, 82, 127));
        btnEdit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icon pensil.png"))); // NOI18N
        btnEdit.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEdit.setPreferredSize(new java.awt.Dimension(61, 42));
        btnEdit.addActionListener(this::btnEditActionPerformed);

        btnHapus.setBackground(new java.awt.Color(223, 82, 127));
        btnHapus.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icon sampah.png"))); // NOI18N
        btnHapus.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnHapus.setPreferredSize(new java.awt.Dimension(61, 42));
        btnHapus.addActionListener(this::btnHapusActionPerformed);

        btnCetak.setBackground(new java.awt.Color(223, 82, 127));
        btnCetak.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/trolli.png"))); // NOI18N
        btnCetak.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCetak.setPreferredSize(new java.awt.Dimension(61, 42));
        btnCetak.addActionListener(this::btnCetakActionPerformed);

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(pnlCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 124, Short.MAX_VALUE)
                .addComponent(btnCetak, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(pnlCari, javax.swing.GroupLayout.DEFAULT_SIZE, 42, Short.MAX_VALUE)
                        .addComponent(btnEdit, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnCetak, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(11, Short.MAX_VALUE))
        );

        add(jPanel8, java.awt.BorderLayout.PAGE_START);

        pnlUtama.setBackground(new java.awt.Color(255, 255, 255));
        pnlUtama.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));
        pnlUtama.setOpaque(false);
        pnlUtama.setLayout(new java.awt.BorderLayout());

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        pnlUtama.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        add(pnlUtama, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField8jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField8jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField8jTextField1ActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        // TODO add your handling code here:
        edit();
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
        // TODO add your handling code here:
        cetak();
    }//GEN-LAST:event_btnCetakActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // TODO add your handling code here:
        hapus();
    }//GEN-LAST:event_btnHapusActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCetak;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnHapus;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField8;
    private javax.swing.JPanel pnlCari;
    private javax.swing.JPanel pnlUtama;
    // End of variables declaration//GEN-END:variables
}
