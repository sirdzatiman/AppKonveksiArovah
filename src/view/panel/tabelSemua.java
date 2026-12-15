/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view.panel;

import com.formdev.flatlaf.FlatClientProperties;
import java.awt.Frame;
import java.awt.Window;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;
import model.modelPesanan;
import model.modelTransaksi;
import view.popup.cetakPesanan;
import view.popup.editPesanan;
import view.popup.popupKonfirmasiHapus;
import komponen.komponenTabel;
import komponen.komponenCustom;

/**
 *
 * @author Sirdzat
 */
public class tabelSemua extends javax.swing.JPanel {

    private static final String[] KOLOM = {"No. Pesanan", "Nama Pelanggan", "Tanggal", "Deadline", "Status", "Pembayaran"};
    private DefaultTableModel modelTabel;
    private final List<String> daftarId = new ArrayList<>();
    private final SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy", new Locale("id", "ID"));
    private String status = "";
    private Timer tunda;

    /**
     * Creates new form tabelSemua
     */
    public tabelSemua() {
        initComponents();

        komponenCustom.lengkung(btnCetak, btnEdit, btnHapus);
        komponenCustom.panelLengkungGaris(pnlCari);
        komponenCustom.panelLengkungGaris(pnlUtama);

        siapkanTabel();
    }

    private void siapkanTabel() {
        modelTabel = komponenTabel.modelBaru(KOLOM);
        tblSemua.setModel(modelTabel);
        komponenTabel.gaya(tblSemua, jScrollPane1);

        // teks awal "Cari nama/no.pesanan" dijadikan placeholder agar tidak ikut dicari
        String awal = tcari.getText();
        if (!awal.isEmpty()) {
            tcari.setText("");
            tcari.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, awal);
        }

        // cari otomatis 300 ms setelah selesai mengetik
        tunda = new Timer(300, e -> muat());
        tunda.setRepeats(false);

        aturTombolEdit();
    }

    // dipanggil panelPesanan saat tombol filter diklik "", "proses", atau "selesai"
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
        List<modelPesanan> daftar = new modelPesanan().tampilsemua(status, tcari.getText());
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

    // indeks model baris terpilih, -1 jika belum ada yang dipilih
    private int barisTerpilih() {
        int baris = tblSemua.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih pesanan pada tabel terlebih dahulu");
            return -1;
        }
        return tblSemua.convertRowIndexToModel(baris);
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

        JDialog dialog = new JDialog(frame(), "Edit Pesanan", true);
        dialog.setContentPane(panel);
        dialog.pack();
        dialog.setSize(1000, 720);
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
        tcari = new javax.swing.JTextField();
        btnEdit = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnCetak = new javax.swing.JButton();
        pnlUtama = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSemua = new javax.swing.JTable();

        setLayout(new java.awt.BorderLayout());

        jPanel8.setBackground(new java.awt.Color(252, 244, 246));
        jPanel8.setPreferredSize(new java.awt.Dimension(966, 67));

        pnlCari.setBackground(new java.awt.Color(255, 255, 255));
        pnlCari.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        pnlCari.setPreferredSize(new java.awt.Dimension(373, 41));

        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icn cari.png"))); // NOI18N

        tcari.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        tcari.setText("Cari nama/no.pesanan");
        tcari.setBorder(null);
        tcari.setPreferredSize(new java.awt.Dimension(212, 27));
        tcari.addActionListener(this::tcarijTextField1ActionPerformed);
        tcari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tcariKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout pnlCariLayout = new javax.swing.GroupLayout(pnlCari);
        pnlCari.setLayout(pnlCariLayout);
        pnlCariLayout.setHorizontalGroup(
            pnlCariLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCariLayout.createSequentialGroup()
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tcari, javax.swing.GroupLayout.DEFAULT_SIZE, 325, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnlCariLayout.setVerticalGroup(
            pnlCariLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel10, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(tcari, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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

        tblSemua.setModel(new javax.swing.table.DefaultTableModel(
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
        tblSemua.addHierarchyListener(this::tblSemuaHierarchyChanged);
        jScrollPane1.setViewportView(tblSemua);

        pnlUtama.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        add(pnlUtama, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void tcarijTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tcarijTextField1ActionPerformed
        // TODO add your handling code here:
        muat();
    }//GEN-LAST:event_tcarijTextField1ActionPerformed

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

    private void tcariKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tcariKeyReleased
        // TODO add your handling code here:
        tunda.restart();
    }//GEN-LAST:event_tcariKeyReleased

    private void tblSemuaHierarchyChanged(java.awt.event.HierarchyEvent evt) {//GEN-FIRST:event_tblSemuaHierarchyChanged
        // TODO add your handling code here:
        if ((evt.getChangeFlags() & java.awt.event.HierarchyEvent.SHOWING_CHANGED) != 0
                && tblSemua.isShowing()) {
            muat();
        }
    }//GEN-LAST:event_tblSemuaHierarchyChanged


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCetak;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnHapus;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel pnlCari;
    private javax.swing.JPanel pnlUtama;
    private javax.swing.JTable tblSemua;
    private javax.swing.JTextField tcari;
    // End of variables declaration//GEN-END:variables
}
