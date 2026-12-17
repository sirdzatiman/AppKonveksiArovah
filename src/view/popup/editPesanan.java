/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view.popup;

import java.awt.BorderLayout;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import model.modelPesanan;
import komponen.komponenCustom;

/**
 *
 * @author Sirdzat
 */
public class editPesanan extends javax.swing.JPanel {

    private String idPesanan;
    private modelPesanan pesanan;
    private int sudahDibayar;

    private JSpinner spS, spM, spL, spXl;

    /**
     * Creates new form editPesanan
     */
    public editPesanan() {
        initComponents();
        lWa.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lWa.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                hubungiPelanggan();
            }
        });

        komponenCustom.lengkungButton(bSimpan, bBatal);

        cStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Proses", "Selesai"}));

        java.awt.event.KeyAdapter formatKey = new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                formatRupiah((JTextField) e.getSource());
            }
        };

        DocumentListener dl = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                hitungUlang();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                hitungUlang();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                hitungUlang();
            }
        };

        for (JTextField t : new JTextField[]{tTotal, tBiaya, tDp}) {
            t.addKeyListener(formatKey);
            t.getDocument().addDocumentListener(dl);
        }
        tSisa.setEditable(false);

        jPanel42.setLayout(new javax.swing.BoxLayout(jPanel42, javax.swing.BoxLayout.Y_AXIS));
        jPanel45.setLayout(new javax.swing.BoxLayout(jPanel45, javax.swing.BoxLayout.Y_AXIS));

        spS = buatSpinner("S", jPanel42);
        spM = buatSpinner("M", jPanel42);
        spL = buatSpinner("L", jPanel45);
        spXl = buatSpinner("XL", jPanel45);

        spS.addChangeListener(e -> hitungUlang());
        spM.addChangeListener(e -> hitungUlang());
        spL.addChangeListener(e -> hitungUlang());
        spXl.addChangeListener(e -> hitungUlang());

        jPanel23.setBackground(komponenCustom.PINK_MUDA);
        komponenCustom.panelPinggirPink(jPanel23);
        jPanel23.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // panel pembungkus dibuat transparan agar tidak menutupi pink muda dan lengkungan
        for (JPanel p : new JPanel[]{
            jPanel24, jPanel26, jPanel28, jPanel30, jPanel32, jPanel34,
            jPanel25, jPanel27, jPanel29, jPanel33, jPanel35}) {
            p.setOpaque(false);
        }

        jPanel36.setBackground(java.awt.Color.WHITE);
        komponenCustom.panelPinggirPink(jPanel36);
        jPanel36.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        for (JPanel p : new JPanel[]{pDaftarPesanan, jPanel40, jPanel42, jPanel43, jPanel45}) {
            p.setOpaque(false);
        }

        komponenCustom.spinnerPinggirPink(spS, spM, spL, spXl);
        komponenCustom.comboBoxPinggirPink(cStatus);
        komponenCustom.dateChooserPinggirPink(jdDeadline);
        komponenCustom.textFieldPinggirPink(tBiaya, tDp, tItem, tKain, tModel, tNama, tNo, tSisa, tTotal, tWarna);
        komponenCustom.textAreaPinggirPink(jScrollPane1, txtRequest);

    }

    private JSpinner buatSpinner(String judul, JPanel induk) {
        JSpinner sp = new JSpinner(new SpinnerNumberModel(0, 0, 100000, 1));
        sp.setFont(new java.awt.Font("Poppins", 0, 14));
        sp.setPreferredSize(new java.awt.Dimension(120, 36));

        JLabel lbl = new JLabel(judul);
        lbl.setFont(new java.awt.Font("Poppins", 1, 14));
        lbl.setPreferredSize(new java.awt.Dimension(36, 36));

        JPanel baris = new JPanel(new BorderLayout(8, 0));
        baris.setOpaque(false);
        baris.add(lbl, BorderLayout.WEST);
        baris.add(sp, BorderLayout.CENTER);

        JPanel pembungkus = new JPanel(new BorderLayout());
        pembungkus.setOpaque(false);
        pembungkus.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        pembungkus.add(baris, BorderLayout.NORTH);
        pembungkus.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 56));

        induk.add(pembungkus);
        return sp;
    }

    private int angka(JTextField t) {
        String s = t.getText().replaceAll("[^0-9]", "");
        if (s.isEmpty()) {
            return 0;
        }
        return (int) Math.min(Long.parseLong(s.substring(0, Math.min(s.length(), 10))), Integer.MAX_VALUE);
    }

    private int nilai(JSpinner sp) {
        try {
            sp.commitEdit();
        } catch (java.text.ParseException ex) {

        }
        return (Integer) sp.getValue();
    }

    private String rupiah(int angka) {
        java.text.DecimalFormatSymbols sim = new java.text.DecimalFormatSymbols(new java.util.Locale("id", "ID"));
        return "Rp " + new java.text.DecimalFormat("#,##0", sim).format(angka);
    }

    private void formatRupiah(JTextField t) {
        String digit = t.getText().replaceAll("[^0-9]", "");
        String baru = digit.isEmpty() ? "" : rupiah(angka(t));
        if (!baru.equals(t.getText())) {
            t.setText(baru);
            t.setCaretPosition(baru.length());
        }
    }

    private void hitungUlang() {
        if (spXl == null || tBiaya == null || tDp == null || tTotal == null) {
            return;
        }
        int jumlah = nilai(spS) + nilai(spM) + nilai(spL) + nilai(spXl);
        jLabel20.setText(String.valueOf(jumlah));
        int sisa = Math.max(angka(tTotal) + angka(tBiaya) - angka(tDp) - sudahDibayar, 0);
        tSisa.setText(rupiah(sisa));
    }

    public void setIdPesanan(String id) {
        this.idPesanan = id;
        muatData();
    }

    private void muatData() {
        pesanan = new modelPesanan().cariId(idPesanan);
        if (pesanan == null) {
            JOptionPane.showMessageDialog(this, "Data pesanan tidak ditemukan");
            return;
        }

        sudahDibayar = Math.max(pesanan.getTotalHarga() + pesanan.getBiayaTambahan()
                - pesanan.getDp() - pesanan.getSisaPembayaran(), 0);

        tDp.setText(rupiah(pesanan.getDp()));
        tNama.setText(pesanan.getNamaPelanggan());
        tNo.setText(pesanan.getNoWhatsapp());
        tItem.setText(pesanan.getItem());
        tKain.setText(pesanan.getKain());
        tModel.setText(pesanan.getModel());
        tWarna.setText(pesanan.getWarna());
        tTotal.setText(rupiah(pesanan.getTotalHarga()));
        tBiaya.setText(rupiah(pesanan.getBiayaTambahan()));

        spS.setValue(pesanan.getUkuranS());
        spM.setValue(pesanan.getUkuranM());
        spL.setValue(pesanan.getUkuranL());
        spXl.setValue(pesanan.getUkuranXl());

        jdDeadline.setDate(pesanan.getDeadline());
        cStatus.setSelectedItem("selesai".equals(pesanan.getStatusPesanan()) ? "Selesai" : "Proses");
        txtRequest.setText(pesanan.getRequest() == null ? "" : pesanan.getRequest());

        hitungUlang();
    }

    private boolean kosong(JTextField t) {
        return t.getText().trim().isEmpty();
    }

    private void simpan() {
        if (pesanan == null) {
            return;
        }
        if (kosong(tNama) || kosong(tNo) || kosong(tItem) || kosong(tKain)
                || kosong(tWarna)) {
            JOptionPane.showMessageDialog(this, "Field bertanda * harus diisi");
            return;
        }
        if (!tNo.getText().trim().matches("[0-9]{8,15}")) {
            JOptionPane.showMessageDialog(this, "No. WhatsApp harus 8-15 digit angka");
            return;
        }
        if (angka(tTotal) <= 0) {
            JOptionPane.showMessageDialog(this, "Total pembayaran harus diisi");
            return;
        }
        if (jdDeadline.getDate() == null) {
            JOptionPane.showMessageDialog(this, "Deadline harus diisi");
            return;
        }

        // Deadline tidak boleh sebelum hari ini (hanya dicek jika deadline diubah)
        java.sql.Date deadlineBaru = new java.sql.Date(jdDeadline.getDate().getTime());
        boolean deadlineBerubah = pesanan.getDeadline() == null
                || !deadlineBaru.toLocalDate().equals(pesanan.getDeadline().toLocalDate());
        if (deadlineBerubah && deadlineBaru.toLocalDate().isBefore(java.time.LocalDate.now())) {
            JOptionPane.showMessageDialog(this, "Deadline tidak boleh sebelum hari ini");
            return;
        }

        int jumlah = nilai(spS) + nilai(spM) + nilai(spL) + nilai(spXl);
        if (jumlah <= 0) {
            JOptionPane.showMessageDialog(this, "Jumlah ukuran minimal 1");
            return;
        }
        if (angka(tDp) > angka(tTotal) + angka(tBiaya)) {
            JOptionPane.showMessageDialog(this, "DP ditambah pembayaran yang sudah masuk tidak boleh melebihi total + biaya tambahan");
            return;
        }

        pesanan.setNamaPelanggan(tNama.getText().trim());
        pesanan.setNoWhatsapp(tNo.getText().trim());
        pesanan.setItem(tItem.getText().trim());
        pesanan.setKain(tKain.getText().trim());
        pesanan.setModel(tModel.getText().trim());
        pesanan.setWarna(tWarna.getText().trim());
        pesanan.setTotalHarga(angka(tTotal));
        pesanan.setBiayaTambahan(angka(tBiaya));
        pesanan.setDp(angka(tDp));
        pesanan.setUkuranS(nilai(spS));
        pesanan.setUkuranM(nilai(spM));
        pesanan.setUkuranL(nilai(spL));
        pesanan.setUkuranXl(nilai(spXl));
        pesanan.setDeadline(new java.sql.Date(jdDeadline.getDate().getTime()));
        pesanan.setStatusPesanan("Selesai".equals(cStatus.getSelectedItem()) ? "selesai" : "proses");
        pesanan.setRequest(txtRequest.getText());

        if (pesanan.ubah()) {
            JOptionPane.showMessageDialog(this, "Perubahan berhasil disimpan");
            tutup();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan, cek pesan di Output NetBeans");
        }
    }

    private void hubungiPelanggan() {
        String wa = tNo.getText().trim();
        if (wa.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No. WhatsApp belum diisi");
            return;
        }
        java.awt.Window w = javax.swing.SwingUtilities.getWindowAncestor(this);
        java.awt.Frame f = w instanceof java.awt.Frame ? (java.awt.Frame) w : null;

        hubungiPelanggan popup = new hubungiPelanggan(f, true);
        popup.setData(tNama.getText().trim(), wa);
        popup.setLocationRelativeTo(this);
        popup.setVisible(true);
    }

    private void tutup() {
        java.awt.Window w = javax.swing.SwingUtilities.getWindowAncestor(this);
        if (w != null) {
            w.dispose();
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

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel38 = new javax.swing.JPanel();
        bBatal = new javax.swing.JButton();
        bSimpan = new javax.swing.JButton();
        jPanel37 = new javax.swing.JPanel();
        jLabel32 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtRequest = new javax.swing.JTextArea();
        jPanel4 = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        jPanel23 = new javax.swing.JPanel();
        jPanel24 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        jPanel25 = new javax.swing.JPanel();
        tTotal = new javax.swing.JTextField();
        jPanel26 = new javax.swing.JPanel();
        jLabel24 = new javax.swing.JLabel();
        jPanel27 = new javax.swing.JPanel();
        tBiaya = new javax.swing.JTextField();
        jPanel28 = new javax.swing.JPanel();
        jLabel26 = new javax.swing.JLabel();
        jPanel29 = new javax.swing.JPanel();
        tDp = new javax.swing.JTextField();
        jPanel30 = new javax.swing.JPanel();
        jLabel28 = new javax.swing.JLabel();
        jPanel31 = new javax.swing.JPanel();
        tSisa = new javax.swing.JTextField();
        jPanel32 = new javax.swing.JPanel();
        jLabel30 = new javax.swing.JLabel();
        jPanel33 = new javax.swing.JPanel();
        jdDeadline = new com.toedter.calendar.JDateChooser();
        jPanel34 = new javax.swing.JPanel();
        jLabel31 = new javax.swing.JLabel();
        jPanel35 = new javax.swing.JPanel();
        cStatus = new javax.swing.JComboBox<>();
        jPanel5 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        tNama = new javax.swing.JTextField();
        jPanel9 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jPanel39 = new javax.swing.JPanel();
        lWa = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        tNo = new javax.swing.JTextField();
        jPanel12 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        tItem = new javax.swing.JTextField();
        jPanel14 = new javax.swing.JPanel();
        jPanel15 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jPanel16 = new javax.swing.JPanel();
        tKain = new javax.swing.JTextField();
        jPanel17 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jPanel18 = new javax.swing.JPanel();
        tModel = new javax.swing.JTextField();
        jPanel19 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jPanel20 = new javax.swing.JPanel();
        tWarna = new javax.swing.JTextField();
        jPanel21 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        jPanel22 = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jPanel36 = new javax.swing.JPanel();
        pDaftarPesanan = new javax.swing.JPanel();
        jPanel40 = new javax.swing.JPanel();
        jPanel42 = new javax.swing.JPanel();
        jPanel43 = new javax.swing.JPanel();
        jPanel45 = new javax.swing.JPanel();

        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(252, 244, 246));
        jPanel1.setPreferredSize(new java.awt.Dimension(976, 100));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icon pesanann.png"))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Poppins SemiBold", 0, 24)); // NOI18N
        jLabel2.setText("Edit Pesanan");

        jLabel3.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel3.setText("Lihat dan edit informasi lengkap pesanan");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3))
                .addGap(0, 581, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel2.setLayout(new java.awt.BorderLayout(10, 10));

        jPanel3.setLayout(new java.awt.BorderLayout());

        jPanel38.setBackground(new java.awt.Color(255, 255, 255));
        jPanel38.setPreferredSize(new java.awt.Dimension(290, 100));

        bBatal.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        bBatal.setText("Batal");
        bBatal.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        bBatal.setPreferredSize(new java.awt.Dimension(75, 35));
        bBatal.addActionListener(this::bBatalActionPerformed);

        bSimpan.setBackground(new java.awt.Color(223, 82, 127));
        bSimpan.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        bSimpan.setForeground(new java.awt.Color(255, 255, 255));
        bSimpan.setText("Simpan Perubahan");
        bSimpan.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        bSimpan.setPreferredSize(new java.awt.Dimension(75, 35));
        bSimpan.addActionListener(this::bSimpanActionPerformed);

        javax.swing.GroupLayout jPanel38Layout = new javax.swing.GroupLayout(jPanel38);
        jPanel38.setLayout(jPanel38Layout);
        jPanel38Layout.setHorizontalGroup(
            jPanel38Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel38Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(bBatal, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(bSimpan, javax.swing.GroupLayout.DEFAULT_SIZE, 167, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel38Layout.setVerticalGroup(
            jPanel38Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel38Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel38Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bBatal, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(90, Short.MAX_VALUE))
        );

        jPanel3.add(jPanel38, java.awt.BorderLayout.EAST);

        jPanel37.setBackground(new java.awt.Color(255, 255, 255));
        jPanel37.setLayout(new java.awt.BorderLayout());

        jLabel32.setBackground(new java.awt.Color(252, 244, 246));
        jLabel32.setFont(new java.awt.Font("Poppins SemiBold", 0, 15)); // NOI18N
        jLabel32.setText("Request");
        jLabel32.setMaximumSize(new java.awt.Dimension(43, 25));
        jLabel32.setMinimumSize(new java.awt.Dimension(43, 25));
        jLabel32.setPreferredSize(new java.awt.Dimension(43, 25));
        jPanel37.add(jLabel32, java.awt.BorderLayout.PAGE_START);

        txtRequest.setColumns(20);
        txtRequest.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        txtRequest.setRows(5);
        txtRequest.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 5, 1, 1));
        jScrollPane1.setViewportView(txtRequest);

        jPanel37.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel37, java.awt.BorderLayout.CENTER);

        jPanel2.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setPreferredSize(new java.awt.Dimension(290, 489));
        jPanel4.setLayout(new java.awt.BorderLayout(0, 5));

        jLabel21.setFont(new java.awt.Font("Poppins SemiBold", 0, 18)); // NOI18N
        jLabel21.setText("Informasi Pembayaran");
        jLabel21.setPreferredSize(new java.awt.Dimension(43, 30));
        jPanel4.add(jLabel21, java.awt.BorderLayout.PAGE_START);

        jPanel23.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 8, 8, 8));
        jPanel23.setLayout(new java.awt.GridLayout(6, 1, 0, 7));

        jPanel24.setLayout(new java.awt.BorderLayout(0, 7));

        jLabel22.setFont(new java.awt.Font("Poppins SemiBold", 0, 15)); // NOI18N
        jLabel22.setText("Total Pembayaran*");
        jLabel22.setPreferredSize(new java.awt.Dimension(37, 25));
        jPanel24.add(jLabel22, java.awt.BorderLayout.PAGE_START);

        jPanel25.setBackground(new java.awt.Color(255, 255, 255));
        jPanel25.setOpaque(false);
        jPanel25.setLayout(new java.awt.BorderLayout());

        tTotal.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        tTotal.setText("jTextField1");
        jPanel25.add(tTotal, java.awt.BorderLayout.CENTER);

        jPanel24.add(jPanel25, java.awt.BorderLayout.CENTER);

        jPanel23.add(jPanel24);

        jPanel26.setLayout(new java.awt.BorderLayout(0, 7));

        jLabel24.setFont(new java.awt.Font("Poppins SemiBold", 0, 15)); // NOI18N
        jLabel24.setText("Biaya Tambahan");
        jLabel24.setPreferredSize(new java.awt.Dimension(37, 25));
        jPanel26.add(jLabel24, java.awt.BorderLayout.PAGE_START);

        jPanel27.setBackground(new java.awt.Color(255, 255, 255));
        jPanel27.setOpaque(false);
        jPanel27.setLayout(new java.awt.BorderLayout());

        tBiaya.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        tBiaya.setText("jTextField2");
        jPanel27.add(tBiaya, java.awt.BorderLayout.CENTER);

        jPanel26.add(jPanel27, java.awt.BorderLayout.CENTER);

        jPanel23.add(jPanel26);

        jPanel28.setLayout(new java.awt.BorderLayout(0, 7));

        jLabel26.setFont(new java.awt.Font("Poppins SemiBold", 0, 16)); // NOI18N
        jLabel26.setText("DP");
        jLabel26.setPreferredSize(new java.awt.Dimension(37, 25));
        jPanel28.add(jLabel26, java.awt.BorderLayout.PAGE_START);

        jPanel29.setBackground(new java.awt.Color(255, 255, 255));
        jPanel29.setOpaque(false);
        jPanel29.setLayout(new java.awt.BorderLayout());

        tDp.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        tDp.setText("jTextField3");
        jPanel29.add(tDp, java.awt.BorderLayout.CENTER);

        jPanel28.add(jPanel29, java.awt.BorderLayout.CENTER);

        jPanel23.add(jPanel28);

        jPanel30.setLayout(new java.awt.BorderLayout(0, 7));

        jLabel28.setFont(new java.awt.Font("Poppins SemiBold", 0, 16)); // NOI18N
        jLabel28.setText("Sisa Pembayaran");
        jLabel28.setPreferredSize(new java.awt.Dimension(37, 25));
        jPanel30.add(jLabel28, java.awt.BorderLayout.PAGE_START);

        jPanel31.setBackground(new java.awt.Color(255, 255, 255));
        jPanel31.setOpaque(false);
        jPanel31.setLayout(new java.awt.BorderLayout());

        tSisa.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        tSisa.setText("jTextField4");
        jPanel31.add(tSisa, java.awt.BorderLayout.CENTER);

        jPanel30.add(jPanel31, java.awt.BorderLayout.CENTER);

        jPanel23.add(jPanel30);

        jPanel32.setLayout(new java.awt.BorderLayout(0, 7));

        jLabel30.setFont(new java.awt.Font("Poppins SemiBold", 0, 16)); // NOI18N
        jLabel30.setText("Deadline Pesanan*");
        jLabel30.setPreferredSize(new java.awt.Dimension(37, 25));
        jPanel32.add(jLabel30, java.awt.BorderLayout.PAGE_START);

        jPanel33.setOpaque(false);
        jPanel33.setLayout(new java.awt.BorderLayout());
        jPanel33.add(jdDeadline, java.awt.BorderLayout.CENTER);

        jPanel32.add(jPanel33, java.awt.BorderLayout.CENTER);

        jPanel23.add(jPanel32);

        jPanel34.setLayout(new java.awt.BorderLayout(0, 7));

        jLabel31.setFont(new java.awt.Font("Poppins SemiBold", 0, 16)); // NOI18N
        jLabel31.setText("Status Pesanan");
        jLabel31.setPreferredSize(new java.awt.Dimension(37, 25));
        jPanel34.add(jLabel31, java.awt.BorderLayout.PAGE_START);

        jPanel35.setOpaque(false);
        jPanel35.setLayout(new java.awt.BorderLayout());

        cStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cStatus.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel35.add(cStatus, java.awt.BorderLayout.CENTER);

        jPanel34.add(jPanel35, java.awt.BorderLayout.CENTER);

        jPanel23.add(jPanel34);

        jPanel4.add(jPanel23, java.awt.BorderLayout.CENTER);

        jPanel2.add(jPanel4, java.awt.BorderLayout.LINE_END);

        jPanel5.setBackground(new java.awt.Color(252, 244, 246));
        jPanel5.setLayout(new java.awt.BorderLayout());

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setPreferredSize(new java.awt.Dimension(656, 80));
        jPanel8.setLayout(new java.awt.GridLayout(1, 1, 10, 0));

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new java.awt.BorderLayout(0, 7));

        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setFont(new java.awt.Font("Poppins SemiBold", 0, 16)); // NOI18N
        jLabel4.setText("Nama Pelanggan* ");
        jLabel4.setPreferredSize(new java.awt.Dimension(37, 25));
        jPanel6.add(jLabel4, java.awt.BorderLayout.PAGE_START);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setLayout(new java.awt.BorderLayout());

        tNama.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        tNama.setText("jTextField3");
        jPanel7.add(tNama, java.awt.BorderLayout.CENTER);

        jPanel6.add(jPanel7, java.awt.BorderLayout.CENTER);

        jPanel8.add(jPanel6);

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));
        jPanel9.setLayout(new java.awt.BorderLayout(5, 7));

        jLabel6.setFont(new java.awt.Font("Poppins SemiBold", 0, 16)); // NOI18N
        jLabel6.setText("No.Whatsapp*");
        jLabel6.setPreferredSize(new java.awt.Dimension(37, 25));
        jPanel9.add(jLabel6, java.awt.BorderLayout.PAGE_START);

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setPreferredSize(new java.awt.Dimension(50, 39));
        jPanel10.setLayout(new java.awt.BorderLayout());

        jPanel39.setBackground(new java.awt.Color(255, 255, 255));
        jPanel39.setLayout(new java.awt.BorderLayout());

        lWa.setBackground(new java.awt.Color(255, 255, 255));
        lWa.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lWa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/Wa.png"))); // NOI18N
        lWa.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel39.add(lWa, java.awt.BorderLayout.CENTER);

        jPanel10.add(jPanel39, java.awt.BorderLayout.CENTER);

        jPanel9.add(jPanel10, java.awt.BorderLayout.EAST);

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setPreferredSize(new java.awt.Dimension(50, 39));
        jPanel11.setLayout(new java.awt.BorderLayout());

        tNo.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        tNo.setText("jTextField2");
        jPanel11.add(tNo, java.awt.BorderLayout.CENTER);

        jPanel9.add(jPanel11, java.awt.BorderLayout.CENTER);

        jPanel8.add(jPanel9);

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));
        jPanel12.setLayout(new java.awt.BorderLayout(0, 7));

        jLabel9.setBackground(new java.awt.Color(252, 244, 246));
        jLabel9.setFont(new java.awt.Font("Poppins SemiBold", 0, 16)); // NOI18N
        jLabel9.setText("Item*");
        jLabel9.setPreferredSize(new java.awt.Dimension(37, 25));
        jPanel12.add(jLabel9, java.awt.BorderLayout.PAGE_START);

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.setLayout(new java.awt.BorderLayout());

        tItem.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        tItem.setText("jTextField1");
        jPanel13.add(tItem, java.awt.BorderLayout.CENTER);

        jPanel12.add(jPanel13, java.awt.BorderLayout.CENTER);

        jPanel8.add(jPanel12);

        jPanel5.add(jPanel8, java.awt.BorderLayout.PAGE_START);

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));
        jPanel14.setPreferredSize(new java.awt.Dimension(656, 80));
        jPanel14.setLayout(new java.awt.GridLayout(1, 1, 10, 0));

        jPanel15.setBackground(new java.awt.Color(255, 255, 255));
        jPanel15.setLayout(new java.awt.BorderLayout(0, 7));

        jLabel11.setFont(new java.awt.Font("Poppins SemiBold", 0, 16)); // NOI18N
        jLabel11.setText("Kain*");
        jLabel11.setPreferredSize(new java.awt.Dimension(37, 25));
        jPanel15.add(jLabel11, java.awt.BorderLayout.PAGE_START);

        jPanel16.setBackground(new java.awt.Color(255, 255, 255));
        jPanel16.setLayout(new java.awt.BorderLayout());

        tKain.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        tKain.setText("jTextField6");
        jPanel16.add(tKain, java.awt.BorderLayout.CENTER);

        jPanel15.add(jPanel16, java.awt.BorderLayout.CENTER);

        jPanel14.add(jPanel15);

        jPanel17.setBackground(new java.awt.Color(255, 255, 255));
        jPanel17.setLayout(new java.awt.BorderLayout(0, 7));

        jLabel13.setFont(new java.awt.Font("Poppins SemiBold", 0, 16)); // NOI18N
        jLabel13.setText("Model*");
        jLabel13.setPreferredSize(new java.awt.Dimension(37, 25));
        jPanel17.add(jLabel13, java.awt.BorderLayout.PAGE_START);

        jPanel18.setBackground(new java.awt.Color(255, 255, 255));
        jPanel18.setLayout(new java.awt.BorderLayout());

        tModel.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        tModel.setText("jTextField5");
        jPanel18.add(tModel, java.awt.BorderLayout.CENTER);

        jPanel17.add(jPanel18, java.awt.BorderLayout.CENTER);

        jPanel14.add(jPanel17);

        jPanel19.setBackground(new java.awt.Color(255, 255, 255));
        jPanel19.setLayout(new java.awt.BorderLayout(0, 7));

        jLabel15.setFont(new java.awt.Font("Poppins SemiBold", 0, 16)); // NOI18N
        jLabel15.setText("Warna* ");
        jLabel15.setPreferredSize(new java.awt.Dimension(37, 25));
        jPanel19.add(jLabel15, java.awt.BorderLayout.PAGE_START);

        jPanel20.setBackground(new java.awt.Color(255, 255, 255));
        jPanel20.setLayout(new java.awt.BorderLayout());

        tWarna.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        tWarna.setText("jTextField4");
        jPanel20.add(tWarna, java.awt.BorderLayout.CENTER);

        jPanel19.add(jPanel20, java.awt.BorderLayout.CENTER);

        jPanel14.add(jPanel19);

        jPanel5.add(jPanel14, java.awt.BorderLayout.PAGE_END);

        jPanel21.setBackground(new java.awt.Color(255, 255, 255));
        jPanel21.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 1, 1, 1));
        jPanel21.setLayout(new java.awt.BorderLayout());

        jLabel17.setFont(new java.awt.Font("Poppins SemiBold", 0, 15)); // NOI18N
        jLabel17.setText("Daftar Pesanan");
        jLabel17.setMaximumSize(new java.awt.Dimension(43, 20));
        jLabel17.setMinimumSize(new java.awt.Dimension(43, 20));
        jLabel17.setPreferredSize(new java.awt.Dimension(43, 20));
        jPanel21.add(jLabel17, java.awt.BorderLayout.PAGE_START);

        jPanel22.setBackground(new java.awt.Color(255, 255, 255));
        jPanel22.setPreferredSize(new java.awt.Dimension(654, 40));

        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/Titik.png"))); // NOI18N

        jLabel19.setFont(new java.awt.Font("Poppins SemiBold", 0, 14)); // NOI18N
        jLabel19.setText("Jumlah Pesanan    :");

        jLabel20.setBackground(new java.awt.Color(252, 244, 246));
        jLabel20.setFont(new java.awt.Font("Poppins SemiBold", 0, 14)); // NOI18N
        jLabel20.setText("100");

        javax.swing.GroupLayout jPanel22Layout = new javax.swing.GroupLayout(jPanel22);
        jPanel22.setLayout(jPanel22Layout);
        jPanel22Layout.setHorizontalGroup(
            jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel22Layout.createSequentialGroup()
                .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel19)
                .addGap(18, 18, 18)
                .addComponent(jLabel20, javax.swing.GroupLayout.DEFAULT_SIZE, 462, Short.MAX_VALUE))
        );
        jPanel22Layout.setVerticalGroup(
            jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel22Layout.createSequentialGroup()
                .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jLabel20, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel19, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 39, Short.MAX_VALUE)
                    .addComponent(jLabel18, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 1, Short.MAX_VALUE))
        );

        jPanel21.add(jPanel22, java.awt.BorderLayout.PAGE_END);

        jPanel36.setBackground(new java.awt.Color(255, 255, 255));
        jPanel36.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel36.setLayout(new java.awt.BorderLayout());

        pDaftarPesanan.setLayout(new java.awt.GridLayout(1, 1));

        jPanel40.setLayout(new java.awt.BorderLayout());

        jPanel42.setBackground(new java.awt.Color(255, 255, 255));
        jPanel42.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 1, 10));
        jPanel42.setLayout(new java.awt.GridLayout(1, 0));
        jPanel40.add(jPanel42, java.awt.BorderLayout.CENTER);

        pDaftarPesanan.add(jPanel40);

        jPanel43.setLayout(new java.awt.BorderLayout());

        jPanel45.setBackground(new java.awt.Color(255, 255, 255));
        jPanel45.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 1, 10));
        jPanel45.setLayout(new java.awt.GridLayout(1, 0));
        jPanel43.add(jPanel45, java.awt.BorderLayout.CENTER);

        pDaftarPesanan.add(jPanel43);

        jPanel36.add(pDaftarPesanan, java.awt.BorderLayout.CENTER);

        jPanel21.add(jPanel36, java.awt.BorderLayout.CENTER);

        jPanel5.add(jPanel21, java.awt.BorderLayout.CENTER);

        jPanel2.add(jPanel5, java.awt.BorderLayout.CENTER);

        add(jPanel2, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void bBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bBatalActionPerformed
        // TODO add your handling code here:
        tutup();
    }//GEN-LAST:event_bBatalActionPerformed

    private void bSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bSimpanActionPerformed
        // TODO add your handling code here:
        simpan();
    }//GEN-LAST:event_bSimpanActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bBatal;
    private javax.swing.JButton bSimpan;
    private javax.swing.JComboBox<String> cStatus;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel21;
    private javax.swing.JPanel jPanel22;
    private javax.swing.JPanel jPanel23;
    private javax.swing.JPanel jPanel24;
    private javax.swing.JPanel jPanel25;
    private javax.swing.JPanel jPanel26;
    private javax.swing.JPanel jPanel27;
    private javax.swing.JPanel jPanel28;
    private javax.swing.JPanel jPanel29;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel30;
    private javax.swing.JPanel jPanel31;
    private javax.swing.JPanel jPanel32;
    private javax.swing.JPanel jPanel33;
    private javax.swing.JPanel jPanel34;
    private javax.swing.JPanel jPanel35;
    private javax.swing.JPanel jPanel36;
    private javax.swing.JPanel jPanel37;
    private javax.swing.JPanel jPanel38;
    private javax.swing.JPanel jPanel39;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel40;
    private javax.swing.JPanel jPanel42;
    private javax.swing.JPanel jPanel43;
    private javax.swing.JPanel jPanel45;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private com.toedter.calendar.JDateChooser jdDeadline;
    private javax.swing.JLabel lWa;
    private javax.swing.JPanel pDaftarPesanan;
    private javax.swing.JTextField tBiaya;
    private javax.swing.JTextField tDp;
    private javax.swing.JTextField tItem;
    private javax.swing.JTextField tKain;
    private javax.swing.JTextField tModel;
    private javax.swing.JTextField tNama;
    private javax.swing.JTextField tNo;
    private javax.swing.JTextField tSisa;
    private javax.swing.JTextField tTotal;
    private javax.swing.JTextField tWarna;
    private javax.swing.JTextArea txtRequest;
    // End of variables declaration//GEN-END:variables
}
