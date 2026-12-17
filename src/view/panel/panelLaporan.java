/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view.panel;
import java.awt.CardLayout;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import model.modelLaporan;
import komponen.komponenCustom;
import view.popup.detailPemasukan;
import java.io.File;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import komponen.cetakLaporan;

/**
 *
 * @author Sirdzat
 */

public class panelLaporan extends javax.swing.JPanel {

    private final modelLaporan model = new modelLaporan();

    private final tabelPemasukan viewPemasukan = new tabelPemasukan();
    private final tabelPengeluaran viewPengeluaran = new tabelPengeluaran();

    private static final String KARTU_PEMASUKAN = "pemasukan";
    private static final String KARTU_PENGELUARAN = "pengeluaran";

    /**
     * Creates new form panelLaporan
     */
    public panelLaporan() {
        initComponents();

        komponenCustom.lengkung(cBulan, cJenis, tTahun, btnMata);
        komponenCustom.tombolPink(btnCetakLaporan);
        komponenCustom.panelLengkungGaris(pnlPemasukan);
        komponenCustom.panelLengkungGaris(pnlPengeluaran);
        komponenCustom.panelLengkungGaris(pnlKeuntungan);
        komponenCustom.panelLengkungGaris(pnlLaporan);
        siapkanPanelTabel();
        siapkanFilter();
        tampilLaporan();
    }

    private void siapkanPanelTabel() {
        jPanel8.add(viewPemasukan, KARTU_PEMASUKAN);
        jPanel8.add(viewPengeluaran, KARTU_PENGELUARAN);
    }

    private void siapkanFilter() {
        cBulan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{
            "Januari", "Februari", "Maret", "April", "Mei", "Juni",
            "Juli", "Agustus", "September", "Oktober", "November", "Desember"
        }));
        cJenis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{
            "Pemasukan", "Pengeluaran"
        }));

        LocalDate sekarang = LocalDate.now();
        cBulan.setSelectedIndex(sekarang.getMonthValue() - 1);
        tTahun.setText(String.valueOf(sekarang.getYear()));
    }

    private void tampilLaporan() {
        String teksTahun = tTahun.getText().trim();
        if (teksTahun.length() != 4) {
            return;
        }

        int bulan = cBulan.getSelectedIndex() + 1;
        int tahun = Integer.parseInt(teksTahun);

        if (!model.tampilRingkasan(bulan, tahun)) {
            JOptionPane.showMessageDialog(this, "Gagal mengambil ringkasan laporan");
            return;
        }
        lblTotalPemasukan.setText(rupiah(model.getTotalPemasukan()));
        lblTotalPengeluaran.setText(rupiah(model.getTotalPengeluaran()));
        lblLabaBersih.setText(rupiah(model.getLaba()));

        CardLayout cl = (CardLayout) jPanel8.getLayout();
        if (cJenis.getSelectedItem().toString().equals("Pemasukan")) {
            jLabel1.setText("Pemasukan");
            viewPemasukan.tampilData(bulan, tahun);
            cl.show(jPanel8, KARTU_PEMASUKAN);
        } else {
            jLabel1.setText("Pengeluaran");
            viewPengeluaran.tampilData(bulan, tahun);
            cl.show(jPanel8, KARTU_PENGELUARAN);
        }
    }

    private String rupiah(long nominal) {
        NumberFormat nf = NumberFormat.getInstance(new Locale("id", "ID"));
        return "Rp " + nf.format(nominal);
    }

    private void bukaDetailPemasukan() {
        if (!cJenis.getSelectedItem().toString().equals("Pemasukan")) {
            JOptionPane.showMessageDialog(this,
                    "Pengeluaran tidak memiliki detail");
            return;
        }

        String idPesanan = viewPemasukan.getIdTerpilih();
        if (idPesanan == null) {
            JOptionPane.showMessageDialog(this, "Pilih data pemasukan terlebih dahulu");
            return;
        }

        java.awt.Window pemilik = SwingUtilities.getWindowAncestor(this);
        java.awt.Frame frame = pemilik instanceof java.awt.Frame ? (java.awt.Frame) pemilik : null;

        detailPemasukan detail = new detailPemasukan(frame, true);
        detail.setIdPesanan(idPesanan);
        detail.setVisible(true);
    }

    private void cetakLaporan() {
        String teksTahun = tTahun.getText().trim();
        if (teksTahun.length() != 4) {
            JOptionPane.showMessageDialog(this, "Isi tahun 4 digit terlebih dahulu");
            return;
        }

        int bulan = cBulan.getSelectedIndex() + 1;
        int tahun = Integer.parseInt(teksTahun);
        String namaBulan = cBulan.getSelectedItem().toString();

        if (!model.tampilRingkasan(bulan, tahun)) {
            JOptionPane.showMessageDialog(this, "Gagal mengambil ringkasan laporan");
            return;
        }

        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("Simpan Laporan PDF");
        fc.setFileFilter(new FileNameExtensionFilter("Dokumen PDF (*.pdf)", "pdf"));
        fc.setSelectedFile(new File("Laporan_" + namaBulan + "_" + tahun + ".pdf"));
        if (fc.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = fc.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".pdf")) {
            file = new File(file.getParentFile(), file.getName() + ".pdf");
        }
        if (file.exists() && JOptionPane.showConfirmDialog(this,
                "File sudah ada. Timpa?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            cetakLaporan.buat(file, namaBulan, tahun,
                    model.getTotalPemasukan(), model.getTotalPengeluaran(), model.getLaba(),
                    model.tabelPemasukan(bulan, tahun),
                    model.tabelPengeluaran(bulan, tahun));

            int buka = JOptionPane.showConfirmDialog(this,
                    "Laporan tersimpan di:\n" + file.getAbsolutePath() + "\n\nBuka file sekarang?",
                    "Berhasil", JOptionPane.YES_NO_OPTION);
            if (buka == JOptionPane.YES_OPTION && java.awt.Desktop.isDesktopSupported()) {
                java.awt.Desktop.getDesktop().open(file);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal membuat PDF: " + e.getMessage());
        }
    }

    @Override
    public void setVisible(boolean tampil) {
        super.setVisible(tampil);
        if (tampil) {
            tampilLaporan();
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelHeader = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        lblSubJudul = new javax.swing.JLabel();
        panelKonten = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        cBulan = new javax.swing.JComboBox<>();
        tTahun = new javax.swing.JTextField();
        cJenis = new javax.swing.JComboBox<>();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        pnlPemasukan = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        lblTotalPemasukan = new javax.swing.JLabel();
        pnlPengeluaran = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        lblTotalPengeluaran = new javax.swing.JLabel();
        pnlKeuntungan = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        lblLabaBersih = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        pnlLaporan = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        btnMata = new javax.swing.JButton();
        btnCetakLaporan = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();

        setBackground(new java.awt.Color(252, 244, 246));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 18, 20));
        addHierarchyListener(this::formHierarchyChanged);
        setLayout(new java.awt.BorderLayout());

        panelHeader.setBackground(new java.awt.Color(252, 244, 246));
        panelHeader.setPreferredSize(new java.awt.Dimension(966, 91));

        lblJudul.setFont(new java.awt.Font("Poppins SemiBold", 0, 24)); // NOI18N
        lblJudul.setText("Laporan Transaksi");

        lblSubJudul.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        lblSubJudul.setText("Rekap pemasukan,pengeluaran, dan keuangan");

        javax.swing.GroupLayout panelHeaderLayout = new javax.swing.GroupLayout(panelHeader);
        panelHeader.setLayout(panelHeaderLayout);
        panelHeaderLayout.setHorizontalGroup(
            panelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelHeaderLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblJudul)
                    .addComponent(lblSubJudul))
                .addContainerGap(585, Short.MAX_VALUE))
        );
        panelHeaderLayout.setVerticalGroup(
            panelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelHeaderLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblJudul)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSubJudul)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        add(panelHeader, java.awt.BorderLayout.PAGE_START);

        panelKonten.setLayout(new java.awt.BorderLayout());

        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(252, 244, 246));
        jPanel2.setPreferredSize(new java.awt.Dimension(914, 43));
        jPanel2.setLayout(new java.awt.GridLayout(1, 1, 20, 20));

        cBulan.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        cBulan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cBulan.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cBulan.addActionListener(this::cBulanActionPerformed);
        jPanel2.add(cBulan);

        tTahun.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        tTahun.setText("jTextField2");
        tTahun.addActionListener(this::tTahunActionPerformed);
        tTahun.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tTahunKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                tTahunKeyTyped(evt);
            }
        });
        jPanel2.add(tTahun);

        cJenis.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        cJenis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cJenis.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cJenis.addActionListener(this::cJenisActionPerformed);
        jPanel2.add(cJenis);

        jPanel1.add(jPanel2, java.awt.BorderLayout.PAGE_START);

        panelKonten.add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jPanel4.setBackground(new java.awt.Color(252, 244, 246));
        jPanel4.setLayout(new java.awt.BorderLayout());

        jPanel5.setBackground(new java.awt.Color(252, 244, 246));
        jPanel5.setLayout(new java.awt.BorderLayout());

        jPanel6.setBackground(new java.awt.Color(252, 244, 246));
        jPanel6.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 1, 1, 1));
        jPanel6.setLayout(new java.awt.GridLayout(1, 1, 20, 20));

        pnlPemasukan.setBackground(new java.awt.Color(235, 248, 242));

        jLabel2.setFont(new java.awt.Font("Poppins SemiBold", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(6, 140, 63));
        jLabel2.setText("Total Pemasukan");

        lblTotalPemasukan.setFont(new java.awt.Font("Poppins", 1, 32)); // NOI18N
        lblTotalPemasukan.setForeground(new java.awt.Color(6, 140, 63));
        lblTotalPemasukan.setText("Rp 0");

        javax.swing.GroupLayout pnlPemasukanLayout = new javax.swing.GroupLayout(pnlPemasukan);
        pnlPemasukan.setLayout(pnlPemasukanLayout);
        pnlPemasukanLayout.setHorizontalGroup(
            pnlPemasukanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPemasukanLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(pnlPemasukanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTotalPemasukan)
                    .addComponent(jLabel2))
                .addContainerGap(149, Short.MAX_VALUE))
        );
        pnlPemasukanLayout.setVerticalGroup(
            pnlPemasukanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPemasukanLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel2)
                .addGap(42, 42, 42)
                .addComponent(lblTotalPemasukan)
                .addContainerGap(78, Short.MAX_VALUE))
        );

        jPanel6.add(pnlPemasukan);

        pnlPengeluaran.setBackground(new java.awt.Color(254, 236, 238));

        jLabel3.setFont(new java.awt.Font("Poppins SemiBold", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(237, 14, 42));
        jLabel3.setText("Total Pengeluaran");

        lblTotalPengeluaran.setFont(new java.awt.Font("Poppins", 1, 32)); // NOI18N
        lblTotalPengeluaran.setForeground(new java.awt.Color(238, 62, 87));
        lblTotalPengeluaran.setText("Rp 0");

        javax.swing.GroupLayout pnlPengeluaranLayout = new javax.swing.GroupLayout(pnlPengeluaran);
        pnlPengeluaran.setLayout(pnlPengeluaranLayout);
        pnlPengeluaranLayout.setHorizontalGroup(
            pnlPengeluaranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPengeluaranLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(pnlPengeluaranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTotalPengeluaran)
                    .addComponent(jLabel3))
                .addContainerGap(145, Short.MAX_VALUE))
        );
        pnlPengeluaranLayout.setVerticalGroup(
            pnlPengeluaranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPengeluaranLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel3)
                .addGap(42, 42, 42)
                .addComponent(lblTotalPengeluaran)
                .addContainerGap(79, Short.MAX_VALUE))
        );

        jPanel6.add(pnlPengeluaran);

        pnlKeuntungan.setBackground(new java.awt.Color(244, 237, 254));

        jLabel4.setFont(new java.awt.Font("Poppins SemiBold", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(58, 21, 252));
        jLabel4.setText("Keuntungan");

        lblLabaBersih.setFont(new java.awt.Font("Poppins", 1, 32)); // NOI18N
        lblLabaBersih.setForeground(new java.awt.Color(58, 21, 252));
        lblLabaBersih.setText("Rp 0");

        javax.swing.GroupLayout pnlKeuntunganLayout = new javax.swing.GroupLayout(pnlKeuntungan);
        pnlKeuntungan.setLayout(pnlKeuntunganLayout);
        pnlKeuntunganLayout.setHorizontalGroup(
            pnlKeuntunganLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlKeuntunganLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(pnlKeuntunganLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblLabaBersih)
                    .addComponent(jLabel4))
                .addContainerGap(185, Short.MAX_VALUE))
        );
        pnlKeuntunganLayout.setVerticalGroup(
            pnlKeuntunganLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlKeuntunganLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel4)
                .addGap(42, 42, 42)
                .addComponent(lblLabaBersih)
                .addContainerGap(77, Short.MAX_VALUE))
        );

        jPanel6.add(pnlKeuntungan);

        jPanel5.add(jPanel6, java.awt.BorderLayout.CENTER);

        jPanel4.add(jPanel5, java.awt.BorderLayout.PAGE_START);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new java.awt.BorderLayout());

        jPanel9.setBackground(new java.awt.Color(252, 244, 246));

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 914, Short.MAX_VALUE)
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 11, Short.MAX_VALUE)
        );

        jPanel3.add(jPanel9, java.awt.BorderLayout.PAGE_START);

        pnlLaporan.setBackground(new java.awt.Color(255, 255, 255));
        pnlLaporan.setLayout(new java.awt.BorderLayout());

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.setOpaque(false);

        btnMata.setBackground(new java.awt.Color(223, 82, 127));
        btnMata.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/iconMata.png"))); // NOI18N
        btnMata.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnMata.addActionListener(this::btnMataActionPerformed);

        btnCetakLaporan.setBackground(new java.awt.Color(223, 82, 127));
        btnCetakLaporan.setFont(new java.awt.Font("Poppins", 1, 16)); // NOI18N
        btnCetakLaporan.setForeground(new java.awt.Color(255, 255, 255));
        btnCetakLaporan.setText("Cetak Laporan");
        btnCetakLaporan.addActionListener(this::btnCetakLaporanActionPerformed);

        jLabel1.setFont(new java.awt.Font("Poppins", 1, 20)); // NOI18N
        jLabel1.setText("Pemasukan");

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 539, Short.MAX_VALUE)
                .addComponent(btnMata, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnCetakLaporan)
                .addGap(17, 17, 17))
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCetakLaporan, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 41, Short.MAX_VALUE)
                    .addComponent(btnMata, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        pnlLaporan.add(jPanel13, java.awt.BorderLayout.PAGE_START);

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));
        jPanel14.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 15, 15, 15));
        jPanel14.setOpaque(false);
        jPanel14.setLayout(new java.awt.BorderLayout());

        jPanel8.setLayout(new java.awt.CardLayout());
        jPanel14.add(jPanel8, java.awt.BorderLayout.CENTER);

        pnlLaporan.add(jPanel14, java.awt.BorderLayout.CENTER);

        jPanel3.add(pnlLaporan, java.awt.BorderLayout.CENTER);

        jPanel4.add(jPanel3, java.awt.BorderLayout.CENTER);

        panelKonten.add(jPanel4, java.awt.BorderLayout.CENTER);

        add(panelKonten, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void tTahunActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tTahunActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tTahunActionPerformed

    private void btnCetakLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakLaporanActionPerformed
        // TODO add your handling code here:
        cetakLaporan();
    }//GEN-LAST:event_btnCetakLaporanActionPerformed

    private void btnMataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMataActionPerformed
        // TODO add your handling code here:
        bukaDetailPemasukan();
    }//GEN-LAST:event_btnMataActionPerformed

    private void cBulanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cBulanActionPerformed
        // TODO add your handling code here:
        tampilLaporan();
    }//GEN-LAST:event_cBulanActionPerformed

    private void cJenisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cJenisActionPerformed
        // TODO add your handling code here:
        tampilLaporan();
    }//GEN-LAST:event_cJenisActionPerformed

    private void tTahunKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tTahunKeyTyped
        // TODO add your handling code here:
        if (!Character.isDigit(evt.getKeyChar()) || tTahun.getText().length() >= 4) {
            evt.consume();
        }
    }//GEN-LAST:event_tTahunKeyTyped

    private void tTahunKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tTahunKeyReleased
        // TODO add your handling code here:
        if (tTahun.getText().length() == 4) {
            tampilLaporan();
        }
    }//GEN-LAST:event_tTahunKeyReleased

    private void formHierarchyChanged(java.awt.event.HierarchyEvent evt) {//GEN-FIRST:event_formHierarchyChanged
        // TODO add your handling code here:
        if ((evt.getChangeFlags() & java.awt.event.HierarchyEvent.SHOWING_CHANGED) != 0
                && isShowing()) {
            tampilLaporan();
        }
    }//GEN-LAST:event_formHierarchyChanged


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCetakLaporan;
    private javax.swing.JButton btnMata;
    private javax.swing.JComboBox<String> cBulan;
    private javax.swing.JComboBox<String> cJenis;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblLabaBersih;
    private javax.swing.JLabel lblSubJudul;
    private javax.swing.JLabel lblTotalPemasukan;
    private javax.swing.JLabel lblTotalPengeluaran;
    private javax.swing.JPanel panelHeader;
    private javax.swing.JPanel panelKonten;
    private javax.swing.JPanel pnlKeuntungan;
    private javax.swing.JPanel pnlLaporan;
    private javax.swing.JPanel pnlPemasukan;
    private javax.swing.JPanel pnlPengeluaran;
    private javax.swing.JTextField tTahun;
    // End of variables declaration//GEN-END:variables
}
