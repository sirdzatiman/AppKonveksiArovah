/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view.panel;
import com.formdev.flatlaf.FlatClientProperties;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JPanel;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.modelPengeluaran;
import model.session;


/**
 *
 * @author Sirdzat
 */
public class panelPengeluaran1 extends javax.swing.JPanel {

    /**
     * Creates new form panelPengeluaran
     */
    public panelPengeluaran1() {
        initComponents();
        
     
        // Melengkungkan JTextField
        tJumlah.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        tJenis.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        tTotal.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        // Melengkungkan JComboBox dan JScrollPane
        jJumlah.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        cSatuan.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        // Melengkungkan JButton
        btnHapus.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        btnSimpan.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        panelLengkungGaris(pnlJenis);

        loadTable();
        bersihkan();
    }

    String idTerpilih = null;
    void panelLengkung(JPanel p) {
        p.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        p.setUI(new javax.swing.plaf.PanelUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(c.getBackground());
                g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 20, 20);

                g2.dispose();

                super.paint(g, c);
            }
        });

        p.setOpaque(false);
        p.repaint();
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
   void loadTable() {
        DefaultTableModel tabel = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabel.addColumn("ID Pengeluaran");
        tabel.addColumn("Tanggal");
        tabel.addColumn("Jenis Kain");
        tabel.addColumn("Jumlah");
        tabel.addColumn("Satuan");
        tabel.addColumn("Kebutuhan Lain");
        tabel.addColumn("Total Harga");

        modelPengeluaran pengeluaran = new modelPengeluaran();
        List<modelPengeluaran> daftar = pengeluaran.tampilSemua();

        for (int i = 0; i < daftar.size(); i++) {
            String id = daftar.get(i).getIdPengeluaran();
            String tanggal = daftar.get(i).getTanggal();
            String jenis = daftar.get(i).getJenisKain();
            String jumlah = daftar.get(i).getJumlah();
            String satuan = daftar.get(i).getSatuan();
            String lain = daftar.get(i).getKebutuhanLain();
            String total = daftar.get(i).getTotalHarga();

            // 20.00 -> 20, dan kosong tetap kosong
            if (jumlah != null) {
                jumlah = new java.math.BigDecimal(jumlah).stripTrailingZeros().toPlainString();
            }

            Object[] baris = {
                id, tanggal, jenis, jumlah, satuan, lain, total
            };

            tabel.addRow(baris);
        }

        jTable1.setModel(tabel);
        // kolom ID disembunyikan, datanya tetap bisa dibaca lewat getModel()
        jTable1.removeColumn(jTable1.getColumnModel().getColumn(0));
    }
    void bersihkan() {
        idTerpilih = null;
        tJenis.setText("");
        tJumlah.setText("");
        cSatuan.setSelectedIndex(0);
        jTextArea5.setText("");
        tTotal.setText("");
        jTable1.clearSelection();
        btnSimpan.setText("Simpan Pengeluaran");
    }

    // teks kosong -> null, supaya tersimpan NULL di database
    String kosongJadiNull(String teks) {
        if (teks == null || teks.trim().isEmpty()) {
            return null;
        }
        return teks.trim();
    }

    // ambil isi sel tabel, kalau null jadi teks kosong
    String ambil(int baris, int kolom) {
        Object nilai = jTable1.getModel().getValueAt(baris, kolom);
        return nilai == null ? "" : nilai.toString();
    }

//    void panelLengkung(JPanel p) {
//        p.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
//
//        p.setUI(new javax.swing.plaf.PanelUI() {
//            @Override
//            public void paint(Graphics g, JComponent c) {
//                Graphics2D g2 = (Graphics2D) g.create();
//
//                g2.setRenderingHint(
//                    RenderingHints.KEY_ANTIALIASING,
//                    RenderingHints.VALUE_ANTIALIAS_ON
//                );
//
//                g2.setColor(c.getBackground());
//                g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 20, 20);
//
//                g2.dispose();
//
//                super.paint(g, c);
//            }
//        });
//
//        p.setOpaque(false);
//        p.repaint();
//    }
    
//        void simpan() {
//        String total = tTotal.getText().replaceAll("[^0-9]", "");
//
//        if (tJenis.getText().isEmpty() || tJumlah.getText().isEmpty() || total.isEmpty()) {
//            JOptionPane.showMessageDialog(this, "Jenis kain, jumlah, dan total harga wajib diisi");
//            return;
//        }
//
//        try {
//            Double.parseDouble(tJumlah.getText());
//        } catch (NumberFormatException e) {
//            JOptionPane.showMessageDialog(this, "Jumlah harus berupa angka");
//            return;
//        }
//
//        modelPengeluaran p = new modelPengeluaran();
//        p.setJenisKain(tJenis.getText());
//        p.setJumlah(tJumlah.getText());
//        p.setSatuan(cSatuan.getSelectedItem().toString());
//        p.setKebutuhanLain(jTextArea5.getText());
//        p.setTotalHarga(total);
//
//        boolean berhasil;
//        String pesan;
//
//        if (idDipilih == null) {
//            // MODE SIMPAN
//            p.setIdPengeluaran();
//            p.setIdPengguna(session.idPengguna);
//            p.setTanggal(java.time.LocalDate.now().toString());
//            berhasil = p.tambah();
//            pesan = "disimpan";
//        } else {
//            // MODE UBAH
//            p.setIdPengeluaran(idDipilih);
//            berhasil = p.ubah();
//            pesan = "diubah";
//        }
//
//        if (berhasil) {
//            JOptionPane.showMessageDialog(this, "Data berhasil " + pesan);
//            tampil();
//            bersih();
//        } else {
//            JOptionPane.showMessageDialog(this, "Data gagal " + pesan);
//        }
//    }
//    void hapus() {
//        int baris = jTable1.getSelectedRow();
//
//        if (baris == -1) {
//            JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus terlebih dahulu");
//            return;
//        }
//
//        int konfirmasi = JOptionPane.showConfirmDialog(this,
//                "Yakin ingin menghapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
//
//        if (konfirmasi == JOptionPane.YES_OPTION) {
//            modelPengeluaran p = new modelPengeluaran();
//            p.setIdPengeluaran(daftar.get(baris).getIdPengeluaran());
//
//            if (p.hapus()) {
//                JOptionPane.showMessageDialog(this, "Data berhasil dihapus");
//                tampil();
//                bersih();
//            } else {
//                JOptionPane.showMessageDialog(this, "Data gagal dihapus");
//            }
        
    
//        void bersih() {
//        tJenis.setText("");
//        tJumlah.setText("");
//        jTextArea5.setText("");
//        tTotal.setText("");
//        cSatuan.setSelectedIndex(0);
//        jTable1.clearSelection();
//
//        idDipilih = null;
//        btnSimpan.setText("Simpan Pengeluaran");
//    }
//    void bersih() {
//        tJenis.setText("");
//        tJumlah.setText("");
//        jTextArea5.setText("");
//        tTotal.setText("");
//        cSatuan.setSelectedIndex(0);
//        jTable1.clearSelection();
//    }
//        void isiForm() {
//        int baris = jTable1.getSelectedRow();
//        if (baris == -1) {
//            return;
//        }
//
//        modelPengeluaran p = daftar.get(baris);
//
//        idDipilih = p.getIdPengeluaran();
//        tJenis.setText(p.getJenisKain());
//        tJumlah.setText(new java.math.BigDecimal(p.getJumlah()).stripTrailingZeros().toPlainString());
//        cSatuan.setSelectedItem(p.getSatuan());
//        jTextArea5.setText(p.getKebutuhanLain() == null ? "" : p.getKebutuhanLain());
//        tTotal.setText(p.getTotalHarga());
//
//        btnSimpan.setText("Ubah Pengeluaran");
//    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel6 = new javax.swing.JPanel();
        pnlJenis = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        tJenis = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        tJumlah = new javax.swing.JTextField();
        cSatuan = new javax.swing.JComboBox<>();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        tTotal = new javax.swing.JTextField();
        jJumlah = new javax.swing.JScrollPane();
        jTextArea5 = new javax.swing.JTextArea();
        jPanel10 = new javax.swing.JPanel();
        btnHapus = new javax.swing.JButton();
        btnSimpan = new javax.swing.JButton();
        btnBatal1 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(252, 244, 246));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 18, 20));
        setLayout(new java.awt.BorderLayout());

        jPanel6.setBackground(new java.awt.Color(252, 244, 246));
        jPanel6.setLayout(new java.awt.BorderLayout());

        pnlJenis.setBackground(new java.awt.Color(255, 255, 255));
        pnlJenis.setPreferredSize(new java.awt.Dimension(330, 673));

        jLabel19.setFont(new java.awt.Font("Poppins SemiBold", 0, 20)); // NOI18N
        jLabel19.setText("Jenis Kain");

        tJenis.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        tJenis.setText("Katun");

        jLabel20.setFont(new java.awt.Font("Poppins SemiBold", 0, 20)); // NOI18N
        jLabel20.setText("Jumlah");

        tJumlah.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        tJumlah.setText("10");
        tJumlah.addActionListener(this::jTextField2ActionPerformed);

        cSatuan.setFont(new java.awt.Font("Poppins", 0, 12)); // NOI18N
        cSatuan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "cm", "m", "roll" }));
        cSatuan.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cSatuan.addActionListener(this::jComboBox1ActionPerformed);

        jLabel21.setFont(new java.awt.Font("Poppins SemiBold", 0, 20)); // NOI18N
        jLabel21.setText("Kebutuhan Lain");

        jLabel22.setFont(new java.awt.Font("Poppins SemiBold", 0, 20)); // NOI18N
        jLabel22.setText("Total Harga");

        tTotal.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        tTotal.setText("RP.560.000");
        tTotal.addActionListener(this::tTotalActionPerformed);

        jTextArea5.setColumns(20);
        jTextArea5.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jTextArea5.setRows(5);
        jTextArea5.setText("Contoh Manik-manik");
        jJumlah.setViewportView(jTextArea5);

        javax.swing.GroupLayout pnlJenisLayout = new javax.swing.GroupLayout(pnlJenis);
        pnlJenis.setLayout(pnlJenisLayout);
        pnlJenisLayout.setHorizontalGroup(
            pnlJenisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlJenisLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(pnlJenisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlJenisLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(pnlJenisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel21)
                            .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(104, 104, 104))
                    .addGroup(pnlJenisLayout.createSequentialGroup()
                        .addGroup(pnlJenisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlJenisLayout.createSequentialGroup()
                                .addComponent(tJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cSatuan, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(tJenis, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pnlJenisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jJumlah, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(tTotal, javax.swing.GroupLayout.Alignment.LEADING)))
                        .addGap(25, 25, 25))))
        );
        pnlJenisLayout.setVerticalGroup(
            pnlJenisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlJenisLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jLabel19)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(tJenis, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(pnlJenisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cSatuan, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(tTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        jPanel6.add(pnlJenis, java.awt.BorderLayout.LINE_END);

        jPanel10.setBackground(new java.awt.Color(252, 244, 246));
        jPanel10.setOpaque(false);
        jPanel10.setPreferredSize(new java.awt.Dimension(980, 158));

        btnHapus.setFont(new java.awt.Font("Poppins", 1, 16)); // NOI18N
        btnHapus.setForeground(new java.awt.Color(223, 82, 127));
        btnHapus.setText("Hapus");
        btnHapus.setPreferredSize(new java.awt.Dimension(91, 50));
        btnHapus.addActionListener(this::btnHapusActionPerformed);

        btnSimpan.setBackground(new java.awt.Color(223, 82, 127));
        btnSimpan.setFont(new java.awt.Font("Poppins", 1, 16)); // NOI18N
        btnSimpan.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpan.setText("Simpan Pengeluaran");
        btnSimpan.setPreferredSize(new java.awt.Dimension(188, 50));
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);

        btnBatal1.setFont(new java.awt.Font("Poppins", 1, 16)); // NOI18N
        btnBatal1.setForeground(new java.awt.Color(223, 82, 127));
        btnBatal1.setText("Batal");
        btnBatal1.setPreferredSize(new java.awt.Dimension(91, 50));
        btnBatal1.addActionListener(this::btnBatal1ActionPerformed);

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                .addContainerGap(656, Short.MAX_VALUE)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 318, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addComponent(btnBatal1, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnHapus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBatal1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(18, Short.MAX_VALUE))
        );

        jPanel6.add(jPanel10, java.awt.BorderLayout.PAGE_END);

        jPanel2.setOpaque(false);
        jPanel2.setPreferredSize(new java.awt.Dimension(650, 510));
        jPanel2.setLayout(new java.awt.BorderLayout());

        jPanel3.setOpaque(false);
        jPanel3.setPreferredSize(new java.awt.Dimension(15, 524));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 15, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 524, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel3, java.awt.BorderLayout.LINE_END);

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
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTable1);

        jPanel2.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        jPanel6.add(jPanel2, java.awt.BorderLayout.CENTER);

        jPanel1.setBackground(new java.awt.Color(252, 244, 246));
        jPanel1.setOpaque(false);
        jPanel1.setPreferredSize(new java.awt.Dimension(966, 91));

        jLabel1.setFont(new java.awt.Font("Poppins SemiBold", 0, 24)); // NOI18N
        jLabel1.setText("Pengeluaran");

        jLabel2.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel2.setText("Catat pembelian bahan ke supplier");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(702, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jPanel6.add(jPanel1, java.awt.BorderLayout.PAGE_START);

        add(jPanel6, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        // TODO add your handling code here:
    if (session.idPengguna == null) {
            JOptionPane.showMessageDialog(null, "Sesi login tidak ditemukan, silakan login terlebih dahulu!");
            return;
        }

        String total = tTotal.getText().replaceAll("[^0-9]", "");
        String jumlah = kosongJadiNull(tJumlah.getText());

        // hanya total harga yang wajib
        if (total.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Total harga wajib diisi!");
            return;
        }

        // jumlah opsional, tapi kalau diisi harus angka
        if (jumlah != null) {
            try {
                Double.parseDouble(jumlah);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Jumlah harus berupa angka!");
                return;
            }
        }

        modelPengeluaran pengeluaran = new modelPengeluaran();
        pengeluaran.setJenisKain(kosongJadiNull(tJenis.getText()));
        pengeluaran.setJumlah(jumlah);
        pengeluaran.setSatuan(cSatuan.getSelectedItem().toString());
        pengeluaran.setKebutuhanLain(kosongJadiNull(jTextArea5.getText()));
        pengeluaran.setTotalHarga(total);

        boolean simpan;
        if (idTerpilih == null) {
            // tambah pengeluaran baru
            pengeluaran.setIdPengeluaran();
            pengeluaran.setIdPengguna(session.idPengguna);
            pengeluaran.setTanggal(java.time.LocalDate.now().toString());
            simpan = pengeluaran.tambah();
        } else {
            // ubah pengeluaran yang dipilih
            pengeluaran.setIdPengeluaran(idTerpilih);
            simpan = pengeluaran.ubah();
        }

        if (simpan == true) {
            JOptionPane.showMessageDialog(null, "Data Berhasil Disimpan");
            bersihkan();
        } else {
            JOptionPane.showMessageDialog(null, "Data Gagal Disimpan");
        }
        loadTable();                          
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // TODO add your handling code here:
//        hapus();
    if (idTerpilih == null) {
            JOptionPane.showMessageDialog(null, "Pilih data yang ingin dihapus!");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(null,
                "Yakin ingin menghapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        modelPengeluaran pengeluaran = new modelPengeluaran();
        pengeluaran.setIdPengeluaran(idTerpilih);

        boolean hapus = pengeluaran.hapus();
        if (hapus == true) {
            JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus");
            bersihkan();
        } else {
            JOptionPane.showMessageDialog(null, "Data Gagal Dihapus");
        }
        loadTable();
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnBatal1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatal1ActionPerformed
        // TODO add your handling code here:
         bersihkan();         
    }//GEN-LAST:event_btnBatal1ActionPerformed

    private void tTotalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tTotalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tTotalActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // TODO add your handling code here:
         int baris = jTable1.getSelectedRow();
        if (baris == -1) {
            return;
        }

        idTerpilih = ambil(baris, 0);
        tJenis.setText(ambil(baris, 2));
        tJumlah.setText(ambil(baris, 3));
        cSatuan.setSelectedItem(ambil(baris, 4));
        jTextArea5.setText(ambil(baris, 5));
        tTotal.setText(ambil(baris, 6));
        btnSimpan.setText("Ubah Pengeluaran");
    }//GEN-LAST:event_jTable1MouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatal1;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JComboBox<String> cSatuan;
    private javax.swing.JScrollPane jJumlah;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextArea jTextArea5;
    private javax.swing.JPanel pnlJenis;
    private javax.swing.JTextField tJenis;
    private javax.swing.JTextField tJumlah;
    private javax.swing.JTextField tTotal;
    // End of variables declaration//GEN-END:variables
}
