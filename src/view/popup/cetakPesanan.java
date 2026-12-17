/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package view.popup;

import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.text.SimpleDateFormat;
import java.util.Locale;
import model.modelPesanan;
import model.modelTransaksi;
import komponen.komponenCustom;

/**
 *
 * @author Sirdzat
 */
public class cetakPesanan extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(cetakPesanan.class.getName());

    private final SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy", new Locale("id", "ID"));
    private String idPesanan;
    private modelPesanan pesanan;
    private JTextField txtTunai;
    private java.sql.Date tanggalStruk;

    /**
     * Creates new form cetakPesanan
     */
    public cetakPesanan(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        komponenCustom.lengkungButton(bBatal, bBayar);
        komponenCustom.lengkungKomponen(tKembalian);
        komponenCustom.textFieldPinggirPink(tKembalian);

        // ganti label tunai jadi text field
        txtTunai = new JTextField();
        txtTunai.setFont(tTunai.getFont());
        txtTunai.putClientProperty(com.formdev.flatlaf.FlatClientProperties.PLACEHOLDER_TEXT,
                "Kosongkan jika belum bayar");
        ((javax.swing.GroupLayout) jPanel3.getLayout()).replace(tTunai, txtTunai);

        pasangFormatTunai();

        // background panel dipakai panelPinggirPink untuk mengisi bentuk
        p1.setBackground(java.awt.Color.WHITE);
        p2.setBackground(java.awt.Color.WHITE);
        p3.setBackground(java.awt.Color.WHITE);
        p4.setBackground(java.awt.Color.WHITE);

        // panel pinggir pink
        komponenCustom.panelPinggirPink(p1);
        komponenCustom.panelPinggirPink(p2);
        komponenCustom.panelPinggirPink(p3);
        komponenCustom.panelPinggirPink(p4);
        komponenCustom.panelPinggirPink(jPanel3);

        // panel anak dibuat transparan supaya lengkung dan garis pink tidak tertutup
        for (javax.swing.JPanel p : new javax.swing.JPanel[]{
            jPanel6, jPanel11, jPanel22, jPanel37, jPanel43, jPanel19}) {
            p.setOpaque(false);
        }

        // kotak Size dan Request: hilangkan border ganda dan background scroll pane
        jScrollPane6.setBorder(null);
        jScrollPane1.setBorder(null);
        jScrollPane6.setOpaque(false);
        jScrollPane1.setOpaque(false);
        jScrollPane6.getViewport().setOpaque(false);
        jScrollPane1.getViewport().setOpaque(false);
        txtUkuran.setOpaque(false);
        txtRequest.setOpaque(false);

        // text field pinggir pink
        komponenCustom.textFieldPinggirPink(ttotal, tbiaya, tDp, tSisa, txtTunai);

        // field informasi tidak bisa diedit
        ttotal.setEditable(false);
        tbiaya.setEditable(false);
        tDp.setEditable(false);
        tSisa.setEditable(false);

        jPanel3.revalidate();
        jPanel3.repaint();

        txtTunai.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                hitungKembalian();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                hitungKembalian();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                hitungKembalian();
            }
        });
    }

    public void setIdPesanan(String id) {
        this.idPesanan = id;
        muatData();
    }

    private String rupiah(int angka) {
        java.text.DecimalFormatSymbols sim = new java.text.DecimalFormatSymbols(new java.util.Locale("id", "ID"));
        return "Rp " + new java.text.DecimalFormat("#,##0", sim).format(angka);
    }

    private String tanggal(java.util.Date d) {
        return d == null ? "-" : format.format(d);
    }

    private int tunai() {
        String s = txtTunai.getText().replaceAll("[^0-9]", "");
        if (s.isEmpty()) {
            return 0;
        }
        return (int) Math.min(Long.parseLong(s.substring(0, Math.min(s.length(), 10))), Integer.MAX_VALUE);
    }

    private void formatTunai() {
        String digit = txtTunai.getText().replaceAll("[^0-9]", "");
        String baru = digit.isEmpty() ? "" : rupiah(tunai());
        if (!baru.equals(txtTunai.getText())) {
            txtTunai.setText(baru);
            txtTunai.setCaretPosition(baru.length());
        }
    }

    private void pasangFormatTunai() {
        ((javax.swing.text.AbstractDocument) txtTunai.getDocument()).setDocumentFilter(
                new javax.swing.text.DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String str,
                    javax.swing.text.AttributeSet a) throws javax.swing.text.BadLocationException {
                replace(fb, offset, 0, str, a);
            }

            @Override
            public void remove(FilterBypass fb, int offset, int length)
                    throws javax.swing.text.BadLocationException {
                replace(fb, offset, length, "", null);
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String text,
                    javax.swing.text.AttributeSet a) throws javax.swing.text.BadLocationException {
                String lama = fb.getDocument().getText(0, fb.getDocument().getLength());
                String baru = new StringBuilder(lama)
                        .replace(offset, offset + length, text == null ? "" : text).toString();
                String digit = baru.replaceAll("[^0-9]", "");
                if (digit.length() > 9) {
                    digit = digit.substring(0, 9);
                }
                String hasil = digit.isEmpty() ? "" : rupiah(Integer.parseInt(digit));
                fb.replace(0, lama.length(), hasil, a);
            }
        });
    }

    private void muatData() {
        pesanan = new modelPesanan().cariId(idPesanan);
        if (pesanan == null) {
            JOptionPane.showMessageDialog(this, "Data pesanan tidak ditemukan");
            return;
        }

        lblNoPesanan.setText(pesanan.getNoPesanan());
        lblTanggalPesanan.setText(tanggal(pesanan.getTanggalPesan()));
        lblTanggalSelesai.setText(tanggal(pesanan.getTanggalSelesai()));
        lblStatus.setText("selesai".equals(pesanan.getStatusPesanan()) ? "Selesai" : "Proses");
        lblPembayaran.setText("lunas".equals(pesanan.getStatusPembayaran()) ? "Lunas" : "DP");
        lblTanggalLunas.setText(tanggal(pesanan.getTanggalLunas()));

        lblNama.setText(pesanan.getNamaPelanggan());
        lblWa.setText(pesanan.getNoWhatsapp());
        lblItem.setText(pesanan.getItem());
        lblKain.setText(pesanan.getKain());
        lblModel.setText(pesanan.getModel());
        lblWarna.setText(pesanan.getWarna());

        StringBuilder size = new StringBuilder();
        if (pesanan.getUkuranS() > 0) {
            size.append("S  : ").append(pesanan.getUkuranS()).append("\n");
        }
        if (pesanan.getUkuranM() > 0) {
            size.append("M  : ").append(pesanan.getUkuranM()).append("\n");
        }
        if (pesanan.getUkuranL() > 0) {
            size.append("L  : ").append(pesanan.getUkuranL()).append("\n");
        }
        if (pesanan.getUkuranXl() > 0) {
            size.append("XL : ").append(pesanan.getUkuranXl()).append("\n");
        }
        txtUkuran.setText(size.toString());
        txtUkuran.setEditable(false);

        txtRequest.setText(pesanan.getRequest() == null ? "" : pesanan.getRequest());
        txtRequest.setEditable(false);

        lblJumlah.setText(String.valueOf(pesanan.getJumlahPesanan()));

        ttotal.setText(rupiah(pesanan.getTotalHarga()));
        tbiaya.setText(rupiah(pesanan.getBiayaTambahan()));
        tDp.setText(rupiah(pesanan.getDp()));
        tSisa.setText(rupiah(pesanan.getSisaPembayaran()));

        // kolom tunai hanya dipakai kalau masih ada sisa. Tombol cetak SELALU aktif,
        // jadi struk bisa dicetak walau baru DP, atau dicetak ulang kalau sudah lunas.
        boolean lunas = pesanan.getSisaPembayaran() <= 0;
        txtTunai.setText("");
        txtTunai.setEnabled(!lunas);
        bBayar.setEnabled(true);

        hitungKembalian();
    }

    private void hitungKembalian() {
        if (pesanan == null) {
            tKembalian.setText(rupiah(0));
            return;
        }
        int kembalian = Math.max(tunai() - pesanan.getSisaPembayaran(), 0);
        tKembalian.setText(rupiah(kembalian));
    }

    private void cetak() {
        if (pesanan == null) {
            return;
        }

        int tunai = tunai();
        boolean sudahLunas = pesanan.getSisaPembayaran() <= 0;
        boolean adaPembayaran = !sudahLunas && tunai > 0;

        if (adaPembayaran) {
            if (tunai < pesanan.getSisaPembayaran()) {
                int jawab = JOptionPane.showConfirmDialog(this,
                        "Tunai kurang dari sisa pembayaran.\nCatat sebagai cicilan lalu cetak struk?",
                        "Konfirmasi", JOptionPane.YES_NO_OPTION);
                if (jawab != JOptionPane.YES_OPTION) {
                    return;
                }
            }

            modelTransaksi transaksi = new modelTransaksi();
            transaksi.setIdPesanan(idPesanan);
            if (transaksi.bayar(tunai) < 0) {
                JOptionPane.showMessageDialog(this,
                        "Pembayaran gagal (pastikan sudah login), cek Output NetBeans");
                return;
            }
            tanggalStruk = new java.sql.Date(System.currentTimeMillis());
        } else {
            tanggalStruk = sudahLunas && pesanan.getTanggalLunas() != null
                    ? pesanan.getTanggalLunas() : pesanan.getTanggalPesan();
        }

        pesanan = new modelPesanan().cariId(idPesanan);

        bukaStruk();
        dispose();
    }

    private void bukaStruk() {
        java.awt.Window pemilik = getOwner();
        java.awt.Frame frame = pemilik instanceof java.awt.Frame ? (java.awt.Frame) pemilik : null;

        int tunaiStruk = pesanan.getTunai();
        int kembalianStruk = pesanan.getKembalian();

        cetakStruk struk = new cetakStruk(frame, true);
        struk.setData(pesanan, tunaiStruk, tunaiStruk - kembalianStruk, kembalianStruk, tanggalStruk);
        struk.setLocationRelativeTo(this);
        struk.setVisible(true);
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
        jPanel5 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        bBayar = new javax.swing.JButton();
        bBatal = new javax.swing.JButton();
        jLabel40 = new javax.swing.JLabel();
        lblJumlah = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        ttotal = new javax.swing.JTextField();
        tbiaya = new javax.swing.JTextField();
        tDp = new javax.swing.JTextField();
        tSisa = new javax.swing.JTextField();
        tTunai = new javax.swing.JTextField();
        tKembalian = new javax.swing.JTextField();
        jPanel4 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jPanel29 = new javax.swing.JPanel();
        p1 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jPanel31 = new javax.swing.JPanel();
        jLabel45 = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        lblNoPesanan = new javax.swing.JLabel();
        jPanel32 = new javax.swing.JPanel();
        jLabel48 = new javax.swing.JLabel();
        jLabel49 = new javax.swing.JLabel();
        lblTanggalPesanan = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        jLabel51 = new javax.swing.JLabel();
        jLabel52 = new javax.swing.JLabel();
        lblTanggalSelesai = new javax.swing.JLabel();
        jPanel16 = new javax.swing.JPanel();
        jLabel54 = new javax.swing.JLabel();
        jLabel55 = new javax.swing.JLabel();
        lblStatus = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        jLabel57 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        lblPembayaran = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        lblTanggalLunas = new javax.swing.JLabel();
        jPanel17 = new javax.swing.JPanel();
        jPanel21 = new javax.swing.JPanel();
        p2 = new javax.swing.JPanel();
        jPanel22 = new javax.swing.JPanel();
        jPanel23 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        lblNama = new javax.swing.JLabel();
        jPanel24 = new javax.swing.JPanel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        lblWa = new javax.swing.JLabel();
        jPanel25 = new javax.swing.JPanel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        lblItem = new javax.swing.JLabel();
        jPanel36 = new javax.swing.JPanel();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        lblKain = new javax.swing.JLabel();
        jPanel37 = new javax.swing.JPanel();
        jPanel28 = new javax.swing.JPanel();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        lblModel = new javax.swing.JLabel();
        jPanel38 = new javax.swing.JPanel();
        jLabel37 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        lblWarna = new javax.swing.JLabel();
        jPanel41 = new javax.swing.JPanel();
        p3 = new javax.swing.JPanel();
        jLabel58 = new javax.swing.JLabel();
        jPanel43 = new javax.swing.JPanel();
        jScrollPane6 = new javax.swing.JScrollPane();
        txtUkuran = new javax.swing.JTextArea();
        p4 = new javax.swing.JPanel();
        jLabel59 = new javax.swing.JLabel();
        jPanel19 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtRequest = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(862, 686));

        jPanel1.setBackground(new java.awt.Color(252, 244, 246));
        jPanel1.setPreferredSize(new java.awt.Dimension(823, 79));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icon detail pesanan.png"))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Poppins SemiBold", 0, 24)); // NOI18N
        jLabel2.setText("Cetak Pesanan");
        jLabel2.setPreferredSize(new java.awt.Dimension(383, 36));

        jLabel3.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel3.setText("Cetak pesanan yang telah selesai");
        jLabel3.setPreferredSize(new java.awt.Dimension(382, 19));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 766, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, java.awt.BorderLayout.NORTH);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        jPanel5.setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(822, 50));

        bBayar.setBackground(new java.awt.Color(223, 82, 127));
        bBayar.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        bBayar.setForeground(new java.awt.Color(255, 255, 255));
        bBayar.setText("Bayar");
        bBayar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        bBayar.addActionListener(this::bBayarActionPerformed);

        bBatal.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        bBatal.setText("Batal");
        bBatal.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        bBatal.addActionListener(this::bBatalActionPerformed);

        jLabel40.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel40.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/Titik.png"))); // NOI18N
        jLabel40.setText("Total pesanan : ");

        lblJumlah.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        lblJumlah.setText("60");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jLabel40)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 512, Short.MAX_VALUE)
                .addComponent(bBatal, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(146, 146, 146)
                .addComponent(bBayar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel40, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(bBayar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(bBatal, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel5.add(jPanel2, java.awt.BorderLayout.PAGE_END);

        jPanel3.setBackground(new java.awt.Color(252, 244, 246));
        jPanel3.setMaximumSize(new java.awt.Dimension(330, 467));
        jPanel3.setMinimumSize(new java.awt.Dimension(330, 467));
        jPanel3.setPreferredSize(new java.awt.Dimension(330, 467));

        jLabel4.setFont(new java.awt.Font("Poppins SemiBold", 0, 20)); // NOI18N
        jLabel4.setText("Informasi Pembayaran");
        jLabel4.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 10, 1, 1));

        jLabel5.setFont(new java.awt.Font("Poppins SemiBold", 0, 16)); // NOI18N
        jLabel5.setText("Total Pembayaran*");
        jLabel5.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 15, 1, 1));

        jLabel7.setFont(new java.awt.Font("Poppins SemiBold", 0, 16)); // NOI18N
        jLabel7.setText("Biaya Tambahan ");
        jLabel7.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 15, 1, 1));

        jLabel9.setFont(new java.awt.Font("Poppins SemiBold", 0, 16)); // NOI18N
        jLabel9.setText("Dp");
        jLabel9.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 15, 1, 1));

        jLabel11.setFont(new java.awt.Font("Poppins SemiBold", 0, 16)); // NOI18N
        jLabel11.setText("Sisa Pembayaran*");
        jLabel11.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 15, 1, 1));

        jLabel13.setFont(new java.awt.Font("Poppins SemiBold", 0, 16)); // NOI18N
        jLabel13.setText("Tunai");
        jLabel13.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 15, 1, 1));

        jLabel16.setFont(new java.awt.Font("Poppins SemiBold", 0, 18)); // NOI18N
        jLabel16.setText("Kembalian ");
        jLabel16.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 15, 1, 1));

        ttotal.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        ttotal.setText("Rp.150.000");

        tbiaya.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        tbiaya.setText("Rp.150.000");

        tDp.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        tDp.setText("Rp.150.000");

        tSisa.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        tSisa.setText("Rp.150.000");

        tTunai.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        tTunai.setText("Rp.150.000");

        tKembalian.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        tKembalian.setText("Rp.150.000");
        tKembalian.addActionListener(this::tKembalianActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 330, Short.MAX_VALUE)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(ttotal, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(tbiaya, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(tTunai, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(tKembalian, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(tDp, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(tSisa, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(ttotal, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(tbiaya, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(tDp, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(tSisa, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(tTunai, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(tKembalian, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 109, Short.MAX_VALUE))
        );

        jPanel5.add(jPanel3, java.awt.BorderLayout.LINE_END);

        jPanel4.setLayout(new java.awt.BorderLayout());

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setPreferredSize(new java.awt.Dimension(15, 467));

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 15, Short.MAX_VALUE)
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 572, Short.MAX_VALUE)
        );

        jPanel4.add(jPanel8, java.awt.BorderLayout.LINE_END);

        jPanel9.setLayout(new java.awt.BorderLayout());

        jPanel29.setBackground(new java.awt.Color(255, 255, 255));
        jPanel29.setMaximumSize(new java.awt.Dimension(862, 575));
        jPanel29.setMinimumSize(new java.awt.Dimension(862, 575));
        jPanel29.setLayout(new java.awt.GridLayout(3, 1, 0, 20));

        p1.setPreferredSize(new java.awt.Dimension(774, 163));
        p1.setLayout(new java.awt.GridLayout(1, 2));

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel6.setPreferredSize(new java.awt.Dimension(774, 163));
        jPanel6.setLayout(new java.awt.GridLayout(4, 1));

        jPanel31.setBackground(new java.awt.Color(255, 255, 255));
        jPanel31.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel31.setPreferredSize(new java.awt.Dimension(774, 163));

        jLabel45.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel45.setText("No.Pesanan");

        jLabel46.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel46.setText(":");

        lblNoPesanan.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        lblNoPesanan.setText("jLabel12");

        javax.swing.GroupLayout jPanel31Layout = new javax.swing.GroupLayout(jPanel31);
        jPanel31.setLayout(jPanel31Layout);
        jPanel31Layout.setHorizontalGroup(
            jPanel31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel31Layout.createSequentialGroup()
                .addComponent(jLabel45, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel46)
                .addGap(18, 18, 18)
                .addComponent(lblNoPesanan, javax.swing.GroupLayout.DEFAULT_SIZE, 196, Short.MAX_VALUE))
        );
        jPanel31Layout.setVerticalGroup(
            jPanel31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel31Layout.createSequentialGroup()
                .addGroup(jPanel31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel45, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel46)
                    .addComponent(lblNoPesanan))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel6.add(jPanel31);

        jPanel32.setBackground(new java.awt.Color(255, 255, 255));
        jPanel32.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel32.setPreferredSize(new java.awt.Dimension(774, 163));

        jLabel48.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel48.setText("Tanggal Pesanan");

        jLabel49.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel49.setText(":");

        lblTanggalPesanan.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        lblTanggalPesanan.setText("jLabel13");

        javax.swing.GroupLayout jPanel32Layout = new javax.swing.GroupLayout(jPanel32);
        jPanel32.setLayout(jPanel32Layout);
        jPanel32Layout.setHorizontalGroup(
            jPanel32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel32Layout.createSequentialGroup()
                .addComponent(jLabel48, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel49)
                .addGap(18, 18, 18)
                .addComponent(lblTanggalPesanan, javax.swing.GroupLayout.DEFAULT_SIZE, 196, Short.MAX_VALUE))
        );
        jPanel32Layout.setVerticalGroup(
            jPanel32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel32Layout.createSequentialGroup()
                .addGroup(jPanel32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel48, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel49)
                    .addComponent(lblTanggalPesanan))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel6.add(jPanel32);

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));
        jPanel12.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel12.setPreferredSize(new java.awt.Dimension(774, 163));

        jLabel51.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel51.setText("Tanggal Selesai");

        jLabel52.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel52.setText(":");

        lblTanggalSelesai.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        lblTanggalSelesai.setText("jLabel14");

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addComponent(jLabel51, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel52)
                .addGap(18, 18, 18)
                .addComponent(lblTanggalSelesai, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel12Layout.createSequentialGroup()
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel51, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel52)
                    .addComponent(lblTanggalSelesai))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel6.add(jPanel12);

        jPanel16.setBackground(new java.awt.Color(255, 255, 255));
        jPanel16.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel16.setPreferredSize(new java.awt.Dimension(774, 163));

        jLabel54.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel54.setText("Status");

        jLabel55.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel55.setText(":");

        lblStatus.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        lblStatus.setText("jLabel15");

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addComponent(jLabel54, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel55)
                .addGap(18, 18, 18)
                .addComponent(lblStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel16Layout.createSequentialGroup()
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel54, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel55)
                    .addComponent(lblStatus))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel6.add(jPanel16);

        p1.add(jPanel6);

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel11.setPreferredSize(new java.awt.Dimension(774, 163));
        jPanel11.setLayout(new java.awt.GridLayout(4, 1));

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel13.setPreferredSize(new java.awt.Dimension(774, 163));

        jLabel57.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel57.setText("Pembayaran");

        jLabel17.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel17.setText(":");

        lblPembayaran.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        lblPembayaran.setText("jLabel12");

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addComponent(jLabel57, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel17)
                .addGap(18, 18, 18)
                .addComponent(lblPembayaran, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel57, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel17)
                    .addComponent(lblPembayaran))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel11.add(jPanel13);

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));
        jPanel14.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel14.setPreferredSize(new java.awt.Dimension(774, 163));

        jLabel19.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel19.setText("Tanggal Lunas");

        jLabel20.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel20.setText(":");

        lblTanggalLunas.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        lblTanggalLunas.setText("jLabel13");

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel20)
                .addGap(18, 18, 18)
                .addComponent(lblTanggalLunas, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel14Layout.createSequentialGroup()
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel20)
                    .addComponent(lblTanggalLunas))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel11.add(jPanel14);

        jPanel17.setBackground(new java.awt.Color(255, 255, 255));
        jPanel17.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel17.setPreferredSize(new java.awt.Dimension(774, 163));

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 383, Short.MAX_VALUE)
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 19, Short.MAX_VALUE)
        );

        jPanel11.add(jPanel17);

        jPanel21.setBackground(new java.awt.Color(255, 255, 255));
        jPanel21.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel21.setPreferredSize(new java.awt.Dimension(774, 163));

        javax.swing.GroupLayout jPanel21Layout = new javax.swing.GroupLayout(jPanel21);
        jPanel21.setLayout(jPanel21Layout);
        jPanel21Layout.setHorizontalGroup(
            jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 383, Short.MAX_VALUE)
        );
        jPanel21Layout.setVerticalGroup(
            jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 19, Short.MAX_VALUE)
        );

        jPanel11.add(jPanel21);

        p1.add(jPanel11);

        jPanel29.add(p1);

        p2.setPreferredSize(new java.awt.Dimension(774, 163));
        p2.setLayout(new java.awt.GridLayout(1, 2));

        jPanel22.setBackground(new java.awt.Color(255, 255, 255));
        jPanel22.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel22.setPreferredSize(new java.awt.Dimension(774, 163));
        jPanel22.setLayout(new java.awt.GridLayout(4, 1));

        jPanel23.setBackground(new java.awt.Color(255, 255, 255));
        jPanel23.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel23.setPreferredSize(new java.awt.Dimension(774, 163));

        jLabel22.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel22.setText("Nama Pelanggan");

        jLabel23.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel23.setText(":");

        lblNama.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        lblNama.setText("jLabel12");

        javax.swing.GroupLayout jPanel23Layout = new javax.swing.GroupLayout(jPanel23);
        jPanel23.setLayout(jPanel23Layout);
        jPanel23Layout.setHorizontalGroup(
            jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel23Layout.createSequentialGroup()
                .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel23)
                .addGap(18, 18, 18)
                .addComponent(lblNama, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel23Layout.setVerticalGroup(
            jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel23Layout.createSequentialGroup()
                .addGroup(jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel23)
                    .addComponent(lblNama))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel22.add(jPanel23);

        jPanel24.setBackground(new java.awt.Color(255, 255, 255));
        jPanel24.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel24.setPreferredSize(new java.awt.Dimension(774, 163));

        jLabel25.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel25.setText("No.Whatsapp");

        jLabel26.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel26.setText(":");

        lblWa.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        lblWa.setText("jLabel13");

        javax.swing.GroupLayout jPanel24Layout = new javax.swing.GroupLayout(jPanel24);
        jPanel24.setLayout(jPanel24Layout);
        jPanel24Layout.setHorizontalGroup(
            jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel24Layout.createSequentialGroup()
                .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel26)
                .addGap(18, 18, 18)
                .addComponent(lblWa, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel24Layout.setVerticalGroup(
            jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel24Layout.createSequentialGroup()
                .addGroup(jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel26)
                    .addComponent(lblWa))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel22.add(jPanel24);

        jPanel25.setBackground(new java.awt.Color(255, 255, 255));
        jPanel25.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel25.setPreferredSize(new java.awt.Dimension(774, 163));

        jLabel28.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel28.setText("Item");

        jLabel29.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel29.setText(":");

        lblItem.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        lblItem.setText("jLabel14");

        javax.swing.GroupLayout jPanel25Layout = new javax.swing.GroupLayout(jPanel25);
        jPanel25.setLayout(jPanel25Layout);
        jPanel25Layout.setHorizontalGroup(
            jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel25Layout.createSequentialGroup()
                .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel29)
                .addGap(18, 18, 18)
                .addComponent(lblItem, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel25Layout.setVerticalGroup(
            jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel25Layout.createSequentialGroup()
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel29)
                    .addComponent(lblItem))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel22.add(jPanel25);

        jPanel36.setBackground(new java.awt.Color(255, 255, 255));
        jPanel36.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel36.setPreferredSize(new java.awt.Dimension(774, 163));

        jLabel31.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel31.setText("Kain");

        jLabel32.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel32.setText(":");

        lblKain.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        lblKain.setText("jLabel15");

        javax.swing.GroupLayout jPanel36Layout = new javax.swing.GroupLayout(jPanel36);
        jPanel36.setLayout(jPanel36Layout);
        jPanel36Layout.setHorizontalGroup(
            jPanel36Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel36Layout.createSequentialGroup()
                .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel32)
                .addGap(18, 18, 18)
                .addComponent(lblKain, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel36Layout.setVerticalGroup(
            jPanel36Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel36Layout.createSequentialGroup()
                .addGroup(jPanel36Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel32)
                    .addComponent(lblKain))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel22.add(jPanel36);

        p2.add(jPanel22);

        jPanel37.setBackground(new java.awt.Color(255, 255, 255));
        jPanel37.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel37.setPreferredSize(new java.awt.Dimension(774, 163));
        jPanel37.setLayout(new java.awt.GridLayout(4, 1));

        jPanel28.setBackground(new java.awt.Color(255, 255, 255));
        jPanel28.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel28.setPreferredSize(new java.awt.Dimension(774, 163));

        jLabel34.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel34.setText("Model");

        jLabel35.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel35.setText(":");

        lblModel.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        lblModel.setText("jLabel12");

        javax.swing.GroupLayout jPanel28Layout = new javax.swing.GroupLayout(jPanel28);
        jPanel28.setLayout(jPanel28Layout);
        jPanel28Layout.setHorizontalGroup(
            jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel28Layout.createSequentialGroup()
                .addComponent(jLabel34, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel35)
                .addGap(18, 18, 18)
                .addComponent(lblModel, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel28Layout.setVerticalGroup(
            jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel28Layout.createSequentialGroup()
                .addGroup(jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel34, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel35)
                    .addComponent(lblModel))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel37.add(jPanel28);

        jPanel38.setBackground(new java.awt.Color(255, 255, 255));
        jPanel38.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel38.setPreferredSize(new java.awt.Dimension(774, 163));

        jLabel37.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel37.setText("Warna");

        jLabel38.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel38.setText(":");

        lblWarna.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        lblWarna.setText("jLabel13");

        javax.swing.GroupLayout jPanel38Layout = new javax.swing.GroupLayout(jPanel38);
        jPanel38.setLayout(jPanel38Layout);
        jPanel38Layout.setHorizontalGroup(
            jPanel38Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel38Layout.createSequentialGroup()
                .addComponent(jLabel37, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel38)
                .addGap(18, 18, 18)
                .addComponent(lblWarna, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel38Layout.setVerticalGroup(
            jPanel38Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel38Layout.createSequentialGroup()
                .addGroup(jPanel38Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel37, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel38)
                    .addComponent(lblWarna))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel37.add(jPanel38);

        p2.add(jPanel37);

        jPanel29.add(p2);

        jPanel41.setBackground(new java.awt.Color(255, 255, 255));
        jPanel41.setPreferredSize(new java.awt.Dimension(774, 163));
        jPanel41.setLayout(new java.awt.GridLayout(1, 2, 10, 0));

        p3.setBackground(new java.awt.Color(255, 255, 255));
        p3.setPreferredSize(new java.awt.Dimension(774, 163));
        p3.setLayout(new java.awt.BorderLayout());

        jLabel58.setBackground(new java.awt.Color(255, 255, 255));
        jLabel58.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel58.setText("Size ");
        jLabel58.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 1, 1));
        p3.add(jLabel58, java.awt.BorderLayout.PAGE_START);

        jPanel43.setBackground(new java.awt.Color(255, 255, 255));
        jPanel43.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 10, 10, 10));
        jPanel43.setLayout(new java.awt.BorderLayout());

        txtUkuran.setColumns(20);
        txtUkuran.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        txtUkuran.setRows(5);
        jScrollPane6.setViewportView(txtUkuran);

        jPanel43.add(jScrollPane6, java.awt.BorderLayout.CENTER);

        p3.add(jPanel43, java.awt.BorderLayout.CENTER);

        jPanel41.add(p3);

        p4.setBackground(new java.awt.Color(255, 255, 255));
        p4.setLayout(new java.awt.BorderLayout());

        jLabel59.setBackground(new java.awt.Color(255, 255, 255));
        jLabel59.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel59.setText("Request :");
        jLabel59.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 1, 1));
        p4.add(jLabel59, java.awt.BorderLayout.PAGE_START);

        jPanel19.setBackground(new java.awt.Color(255, 255, 255));
        jPanel19.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 10, 10, 10));
        jPanel19.setLayout(new java.awt.BorderLayout());

        txtRequest.setColumns(20);
        txtRequest.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        txtRequest.setRows(5);
        jScrollPane1.setViewportView(txtRequest);

        jPanel19.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        p4.add(jPanel19, java.awt.BorderLayout.CENTER);

        jPanel41.add(p4);

        jPanel29.add(jPanel41);

        jPanel9.add(jPanel29, java.awt.BorderLayout.CENTER);

        jPanel4.add(jPanel9, java.awt.BorderLayout.CENTER);

        jPanel5.add(jPanel4, java.awt.BorderLayout.CENTER);

        getContentPane().add(jPanel5, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bBatalActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_bBatalActionPerformed

    private void tKembalianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tKembalianActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tKembalianActionPerformed

    private void bBayarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bBayarActionPerformed
        // TODO add your handling code here:
        cetak();
    }//GEN-LAST:event_bBayarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                cetakPesanan dialog = new cetakPesanan(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bBatal;
    private javax.swing.JButton bBayar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel59;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel21;
    private javax.swing.JPanel jPanel22;
    private javax.swing.JPanel jPanel23;
    private javax.swing.JPanel jPanel24;
    private javax.swing.JPanel jPanel25;
    private javax.swing.JPanel jPanel28;
    private javax.swing.JPanel jPanel29;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel31;
    private javax.swing.JPanel jPanel32;
    private javax.swing.JPanel jPanel36;
    private javax.swing.JPanel jPanel37;
    private javax.swing.JPanel jPanel38;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel41;
    private javax.swing.JPanel jPanel43;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JLabel lblItem;
    private javax.swing.JLabel lblJumlah;
    private javax.swing.JLabel lblKain;
    private javax.swing.JLabel lblModel;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblNoPesanan;
    private javax.swing.JLabel lblPembayaran;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTanggalLunas;
    private javax.swing.JLabel lblTanggalPesanan;
    private javax.swing.JLabel lblTanggalSelesai;
    private javax.swing.JLabel lblWa;
    private javax.swing.JLabel lblWarna;
    private javax.swing.JPanel p1;
    private javax.swing.JPanel p2;
    private javax.swing.JPanel p3;
    private javax.swing.JPanel p4;
    private javax.swing.JTextField tDp;
    private javax.swing.JTextField tKembalian;
    private javax.swing.JTextField tSisa;
    private javax.swing.JTextField tTunai;
    private javax.swing.JTextField tbiaya;
    private javax.swing.JTextField ttotal;
    private javax.swing.JTextArea txtRequest;
    private javax.swing.JTextArea txtUkuran;
    // End of variables declaration//GEN-END:variables
}
