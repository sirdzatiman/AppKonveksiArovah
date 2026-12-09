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
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import model.modelPesanan;
import model.modelProfilUsaha;
import model.modelTransaksi;
import model.session;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author Sirdzat
 */
public class panelTransaksi extends javax.swing.JPanel {
    private final String[] daftarUkuran = {"S", "M", "L", "XL"};
    


    /**
     * Creates new form panelTransaksi
     */
    public panelTransaksi() {
        initComponents();
        

        btnBatal.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        bSampah.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        bTambahUkuran.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        btnSimpan.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        pnlRincian.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        tBiaya.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        tDp.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        tItem.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        tKain.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        tModel.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        tNama.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        tSisa.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        tTotal.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        tWa.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        tWarna.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        jDedline.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        jRequest.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        jPanel31.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        jPanel5.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        panelLengkungGaris(pnlTotal);
        panelLengkungGaris(jPanel5);
        
        siapkanForm();
    }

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
    
    private final List<JComboBox<String>> combo = new ArrayList<>();
    private final List<JTextField> jumlah = new ArrayList<>();
    private DocumentListener ketik;

    private void siapkanForm() {
        ketik = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                hitung();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                hitung();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                hitung();
            }
        };

        jPanel21.setLayout(new BoxLayout(jPanel21, BoxLayout.Y_AXIS));
        jPanel22.setLayout(new BoxLayout(jPanel22, BoxLayout.Y_AXIS));
        jScrollPane1.getVerticalScrollBar().setModel(jScrollPane2.getVerticalScrollBar().getModel());

        tTotal.getDocument().addDocumentListener(ketik);
        tDp.getDocument().addDocumentListener(ketik);
        tBiaya.getDocument().addDocumentListener(ketik);
        tSisa.setEditable(false);

        kosongkan();
    }

    private void tambahBaris() {
        JComboBox<String> c = new JComboBox<>(daftarUkuran);
        JTextField t = new JTextField();
        c.setFont(new java.awt.Font("Poppins", 0, 14));
        t.setFont(new java.awt.Font("Poppins", 0, 14));
        c.setSelectedIndex(Math.min(combo.size(), 3));
        c.addActionListener(e -> hitung());
        t.getDocument().addDocumentListener(ketik);

        combo.add(c);
        jumlah.add(t);
        jPanel21.add(bungkus(c));
        jPanel22.add(bungkus(t));
        segarkan();
    }

    private JPanel bungkus(JComponent isi) {
        JPanel p = new JPanel(new java.awt.BorderLayout());
        p.setOpaque(false);
        p.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        p.setPreferredSize(new java.awt.Dimension(100, 50));
        p.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 50));
        p.add(isi);
        return p;
    }

    private void segarkan() {
        jPanel21.revalidate();
        jPanel22.revalidate();
        jPanel21.repaint();
        jPanel22.repaint();
    }

    private void tambahUkuran() {
        if (combo.size() >= 4) {
            pesan("Maksimal 4 baris ukuran");
            return;
        }
        tambahBaris();
        // gulir ke baris yang baru
        SwingUtilities.invokeLater(() -> jScrollPane2.getVerticalScrollBar()
                .setValue(jScrollPane2.getVerticalScrollBar().getMaximum()));
        hitung();
    }
    

    private void hapusUkuran() {
        int akhir = combo.size() - 1;
        if (akhir < 1) {
            return; // minimal satu baris
        }
        jPanel21.remove(combo.remove(akhir).getParent());
        jPanel22.remove(jumlah.remove(akhir).getParent());
        segarkan();
        hitung();
    }
    
    private int angka(String isi) {
        String s = isi.replaceAll("[^0-9]", "");
        if (s.isEmpty()) {
            return 0;
        }
        return (int) Math.min(Long.parseLong(s.substring(0, Math.min(s.length(), 10))), Integer.MAX_VALUE);
    }

    // menghitung jumlah pesanan dan sisa pembayaran
    private void hitung() {
        modelPesanan p = isiAngka();
        jLabel7.setText(String.valueOf(p.getJumlahPesanan()));
        tSisa.setText(String.valueOf(p.getSisaPembayaran()));
    }
    
    private modelPesanan isiAngka() {
        int[] total = new int[4]; // S, M, L, XL
        for (int i = 0; i < combo.size(); i++) {
            total[combo.get(i).getSelectedIndex()] += angka(jumlah.get(i).getText());
        }

        modelPesanan p = new modelPesanan();
        p.setUkuranS(total[0]);
        p.setUkuranM(total[1]);
        p.setUkuranL(total[2]);
        p.setUkuranXl(total[3]);
        p.setTotalHarga(angka(tTotal.getText()));
        p.setDp(angka(tDp.getText()));
        p.setBiayaTambahan(angka(tBiaya.getText()));
        p.hitung();
        return p;
    }

    private void kosongkan() {
        tambahBaris();
    }

    private void simpan() {
        String nama = tNama.getText().trim();
        String whatsapp = tWa.getText().trim();
        String item = tItem.getText().trim();
        String kain = tKain.getText().trim();
        String warna = tWarna.getText().trim();

        boolean ukuranLengkap = !jumlah.isEmpty();
        for (JTextField f : jumlah) {
            if (angka(f.getText()) == 0) {
                ukuranLengkap = false;
            }
        }

        String kosong = "";
        if (nama.isEmpty()) kosong += "\n- Nama Pelanggan";
        if (whatsapp.isEmpty()) kosong += "\n- No. WhatsApp";
        if (item.isEmpty()) kosong += "\n- Item";
        if (kain.isEmpty()) kosong += "\n- Kain";
        if (warna.isEmpty()) kosong += "\n- Warna";
        if (!ukuranLengkap) kosong += "\n- Rincian Ukuran & Jumlah";
        if (jDedline.getDate() == null) kosong += "\n- Deadline";

        if (!kosong.isEmpty()) {
            pesan("Wajib diisi:" + kosong);
            return;
        }
        if (!whatsapp.matches("[0-9]{8,15}")) {
            pesan("No. WhatsApp harus 8-15 digit angka");
            return;
        }

        modelPesanan p = isiAngka();
        if (p.getTotalHarga() == 0 || p.getDp() > p.getTotalHarga() + p.getBiayaTambahan()) {
            pesan("Periksa total pembayaran dan DP");
            return;
        }

        java.sql.Date hariIni = java.sql.Date.valueOf(LocalDate.now());
        java.sql.Date deadline = new java.sql.Date(jDedline.getDate().getTime());
        if (deadline.toLocalDate().isBefore(LocalDate.now())) {
            pesan("Deadline tidak boleh sebelum hari ini");
            return;
        }

        modelProfilUsaha profil = new modelProfilUsaha().tampil();
        if (profil == null || session.idPengguna == null) {
            pesan("Login dulu dan pastikan data profil usaha ada");
            return;
        }

        p.setIdPengguna(session.idPengguna);
        p.setIdProfil(profil.getIdProfil());
        p.setNamaPelanggan(nama);
        p.setNoWhatsapp(whatsapp);
        p.setItem(item);
        p.setKain(kain);
        p.setModel(tModel.getText().trim());
        p.setWarna(warna);
        p.setRequest(jTextArea2.getText().trim());
        p.setTanggalPesan(hariIni);
        p.setDeadline(deadline);
        if (p.getSisaPembayaran() == 0) {
            p.setTanggalLunas(hariIni);
        }

        modelTransaksi transaksi = new modelTransaksi();
        transaksi.setIdPengguna(session.idPengguna);
        transaksi.setTanggal(hariIni);

        if (transaksi.simpanPesanan(p)) {
            pesan("Pesanan " + p.getNoPesanan() + " berhasil disimpan");
            kosongkan();
        } else {
            pesan("Pesanan gagal disimpan, cek pesan di Output NetBeans");
        }
    }

    private void pesan(String isi) {
        JOptionPane.showMessageDialog(this, isi);
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jCalendar1 = new com.toedter.calendar.JCalendar();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        btnSimpan = new javax.swing.JButton();
        btnBatal = new javax.swing.JButton();
        pnlTotal = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        tTotal = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        tDp = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        tBiaya = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        tSisa = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        jDedline = new com.toedter.calendar.JDateChooser();
        jPanel10 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jPanel32 = new javax.swing.JPanel();
        jPanel34 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        jRequest = new javax.swing.JScrollPane();
        jTextArea2 = new javax.swing.JTextArea();
        jPanel12 = new javax.swing.JPanel();
        jPanel24 = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jPanel25 = new javax.swing.JPanel();
        jPanel26 = new javax.swing.JPanel();
        tNama = new javax.swing.JTextField();
        tWa = new javax.swing.JTextField();
        tItem = new javax.swing.JTextField();
        jPanel27 = new javax.swing.JPanel();
        jPanel28 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel29 = new javax.swing.JPanel();
        jPanel30 = new javax.swing.JPanel();
        tKain = new javax.swing.JTextField();
        tModel = new javax.swing.JTextField();
        tWarna = new javax.swing.JTextField();
        jPanel5 = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        jPanel31 = new javax.swing.JPanel();
        jPanel23 = new javax.swing.JPanel();
        bSampah = new javax.swing.JButton();
        bTambahUkuran = new javax.swing.JButton();
        jLabel14 = new javax.swing.JLabel();
        jPanel33 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        pnlRincian = new javax.swing.JPanel();
        jPanel14 = new javax.swing.JPanel();
        jPanel15 = new javax.swing.JPanel();
        jPanel17 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jPanel16 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jPanel18 = new javax.swing.JPanel();
        jPanel20 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel21 = new javax.swing.JPanel();
        jPanel19 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jPanel22 = new javax.swing.JPanel();

        setBackground(new java.awt.Color(252, 244, 246));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 18, 20));
        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(252, 244, 246));
        jPanel1.setPreferredSize(new java.awt.Dimension(966, 91));

        jLabel1.setFont(new java.awt.Font("Poppins SemiBold", 0, 24)); // NOI18N
        jLabel1.setText("Transaksi Pesanan");

        jLabel2.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel2.setText("Input data pesanan pelanggan");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addContainerGap(767, Short.MAX_VALUE))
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

        add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jPanel2.setBackground(new java.awt.Color(252, 244, 246));
        jPanel2.setLayout(new java.awt.BorderLayout());

        jPanel3.setBackground(new java.awt.Color(252, 244, 246));
        jPanel3.setLayout(new java.awt.BorderLayout(16, 16));

        jPanel8.setPreferredSize(new java.awt.Dimension(292, 622));
        jPanel8.setLayout(new java.awt.BorderLayout());

        jPanel9.setBackground(new java.awt.Color(252, 244, 246));

        btnSimpan.setBackground(new java.awt.Color(223, 82, 127));
        btnSimpan.setFont(new java.awt.Font("Poppins", 1, 16)); // NOI18N
        btnSimpan.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpan.setText("Simpan Pesanan");
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);

        btnBatal.setFont(new java.awt.Font("Poppins", 1, 16)); // NOI18N
        btnBatal.setForeground(new java.awt.Color(126, 118, 120));
        btnBatal.setText("Batal ");
        btnBatal.setPreferredSize(new java.awt.Dimension(120, 50));
        btnBatal.addActionListener(this::btnBatalActionPerformed);

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                .addComponent(btnBatal, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBatal, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(34, Short.MAX_VALUE))
        );

        jPanel8.add(jPanel9, java.awt.BorderLayout.PAGE_END);

        pnlTotal.setBackground(new java.awt.Color(255, 255, 255));

        jLabel9.setFont(new java.awt.Font("Poppins SemiBold", 0, 18)); // NOI18N
        jLabel9.setText("Total Pembayaran");

        tTotal.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        tTotal.setText("Rp.0");
        tTotal.setPreferredSize(new java.awt.Dimension(64, 35));

        jLabel10.setFont(new java.awt.Font("Poppins SemiBold", 0, 18)); // NOI18N
        jLabel10.setText("DP");

        tDp.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        tDp.setText("RP.0");
        tDp.setPreferredSize(new java.awt.Dimension(64, 35));

        jLabel11.setFont(new java.awt.Font("Poppins SemiBold", 0, 18)); // NOI18N
        jLabel11.setText("Biaya Tambahan ");

        tBiaya.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        tBiaya.setText("RP.0");
        tBiaya.setPreferredSize(new java.awt.Dimension(64, 35));

        jLabel12.setFont(new java.awt.Font("Poppins SemiBold", 0, 18)); // NOI18N
        jLabel12.setText("Sisa Pembayaran ");

        tSisa.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        tSisa.setText("Rp.0");
        tSisa.setPreferredSize(new java.awt.Dimension(64, 35));
        tSisa.addActionListener(this::tSisaActionPerformed);

        jLabel13.setFont(new java.awt.Font("Poppins SemiBold", 0, 18)); // NOI18N
        jLabel13.setText("Deadline Pesanan *");

        javax.swing.GroupLayout pnlTotalLayout = new javax.swing.GroupLayout(pnlTotal);
        pnlTotal.setLayout(pnlTotalLayout);
        pnlTotalLayout.setHorizontalGroup(
            pnlTotalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTotalLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlTotalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jDedline, javax.swing.GroupLayout.DEFAULT_SIZE, 271, Short.MAX_VALUE)
                    .addComponent(jLabel11, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel12, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tTotal, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 271, Short.MAX_VALUE)
                    .addComponent(tDp, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(tBiaya, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(tSisa, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel10, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );
        pnlTotalLayout.setVerticalGroup(
            pnlTotalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTotalLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tDp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(tBiaya, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(tSisa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jDedline, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(60, Short.MAX_VALUE))
        );

        jPanel8.add(pnlTotal, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel8, java.awt.BorderLayout.LINE_END);

        jPanel10.setLayout(new java.awt.BorderLayout());

        jPanel11.setPreferredSize(new java.awt.Dimension(670, 100));
        jPanel11.setLayout(new java.awt.BorderLayout());

        jPanel32.setBackground(new java.awt.Color(252, 244, 246));
        jPanel32.setPreferredSize(new java.awt.Dimension(860, 15));

        javax.swing.GroupLayout jPanel32Layout = new javax.swing.GroupLayout(jPanel32);
        jPanel32.setLayout(jPanel32Layout);
        jPanel32Layout.setHorizontalGroup(
            jPanel32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 693, Short.MAX_VALUE)
        );
        jPanel32Layout.setVerticalGroup(
            jPanel32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 15, Short.MAX_VALUE)
        );

        jPanel11.add(jPanel32, java.awt.BorderLayout.PAGE_START);

        jPanel34.setBackground(new java.awt.Color(252, 244, 246));
        jPanel34.setLayout(new java.awt.BorderLayout());

        jLabel17.setBackground(new java.awt.Color(252, 244, 246));
        jLabel17.setFont(new java.awt.Font("Poppins", 1, 16)); // NOI18N
        jLabel17.setText("Request ");
        jPanel34.add(jLabel17, java.awt.BorderLayout.PAGE_START);

        jTextArea2.setColumns(20);
        jTextArea2.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jTextArea2.setRows(5);
        jRequest.setViewportView(jTextArea2);

        jPanel34.add(jRequest, java.awt.BorderLayout.CENTER);

        jPanel11.add(jPanel34, java.awt.BorderLayout.CENTER);

        jPanel10.add(jPanel11, java.awt.BorderLayout.PAGE_END);

        jPanel12.setPreferredSize(new java.awt.Dimension(679, 120));
        jPanel12.setLayout(new java.awt.BorderLayout());

        jPanel24.setBackground(new java.awt.Color(252, 244, 246));
        jPanel24.setLayout(new java.awt.GridLayout(1, 0, 15, 0));

        jLabel21.setBackground(new java.awt.Color(252, 244, 246));
        jLabel21.setFont(new java.awt.Font("Poppins", 1, 16)); // NOI18N
        jLabel21.setText("Nama Pelanggan* ");
        jPanel24.add(jLabel21);

        jLabel20.setFont(new java.awt.Font("Poppins", 1, 16)); // NOI18N
        jLabel20.setText("No.Whatsapp*");
        jPanel24.add(jLabel20);

        jLabel22.setFont(new java.awt.Font("Poppins", 1, 16)); // NOI18N
        jLabel22.setText("Item*");
        jPanel24.add(jLabel22);

        jPanel12.add(jPanel24, java.awt.BorderLayout.PAGE_START);

        jPanel25.setBackground(new java.awt.Color(252, 244, 246));
        jPanel25.setLayout(new java.awt.BorderLayout());

        jPanel26.setBackground(new java.awt.Color(252, 244, 246));
        jPanel26.setPreferredSize(new java.awt.Dimension(576, 35));
        jPanel26.setLayout(new java.awt.GridLayout(1, 3, 15, 0));

        tNama.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        tNama.addActionListener(this::tNamaActionPerformed);
        jPanel26.add(tNama);

        tWa.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        tWa.setPreferredSize(new java.awt.Dimension(116, 30));
        jPanel26.add(tWa);

        tItem.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        tItem.setPreferredSize(new java.awt.Dimension(121, 30));
        jPanel26.add(tItem);

        jPanel25.add(jPanel26, java.awt.BorderLayout.PAGE_START);

        jPanel27.setBackground(new java.awt.Color(252, 244, 246));
        jPanel27.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 1, 1, 1));
        jPanel27.setPreferredSize(new java.awt.Dimension(648, 60));
        jPanel27.setLayout(new java.awt.BorderLayout());

        jPanel28.setBackground(new java.awt.Color(252, 244, 246));
        jPanel28.setPreferredSize(new java.awt.Dimension(60, 19));
        jPanel28.setLayout(new java.awt.GridLayout(1, 0, 15, 0));

        jLabel4.setFont(new java.awt.Font("Poppins", 1, 16)); // NOI18N
        jLabel4.setText("Kain *");
        jPanel28.add(jLabel4);

        jLabel6.setFont(new java.awt.Font("Poppins", 1, 16)); // NOI18N
        jLabel6.setText("Model ");
        jPanel28.add(jLabel6);

        jLabel5.setFont(new java.awt.Font("Poppins", 1, 16)); // NOI18N
        jLabel5.setText("Warna*");
        jPanel28.add(jLabel5);

        jPanel27.add(jPanel28, java.awt.BorderLayout.PAGE_START);

        jPanel29.setBackground(new java.awt.Color(252, 244, 246));
        jPanel29.setLayout(new java.awt.BorderLayout());

        jPanel30.setBackground(new java.awt.Color(252, 244, 246));
        jPanel30.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 5));
        jPanel30.setPreferredSize(new java.awt.Dimension(625, 35));
        jPanel30.setLayout(new java.awt.GridLayout(1, 3, 15, 0));

        tKain.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        tKain.setPreferredSize(new java.awt.Dimension(71, 20));
        tKain.addActionListener(this::tKainActionPerformed);
        jPanel30.add(tKain);

        tModel.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        jPanel30.add(tModel);

        tWarna.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        jPanel30.add(tWarna);

        jPanel29.add(jPanel30, java.awt.BorderLayout.CENTER);

        jPanel27.add(jPanel29, java.awt.BorderLayout.CENTER);

        jPanel25.add(jPanel27, java.awt.BorderLayout.CENTER);

        jPanel12.add(jPanel25, java.awt.BorderLayout.CENTER);

        jPanel10.add(jPanel12, java.awt.BorderLayout.PAGE_START);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new java.awt.BorderLayout());

        jPanel13.setOpaque(false);
        jPanel13.setPreferredSize(new java.awt.Dimension(679, 50));
        jPanel13.setLayout(new java.awt.BorderLayout());

        jPanel31.setBackground(new java.awt.Color(255, 255, 255));
        jPanel31.setPreferredSize(new java.awt.Dimension(860, 80));
        jPanel31.setLayout(new java.awt.BorderLayout());

        jPanel23.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 1, 1, 5));
        jPanel23.setOpaque(false);
        jPanel23.setPreferredSize(new java.awt.Dimension(230, 40));

        bSampah.setBackground(new java.awt.Color(223, 82, 127));
        bSampah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/Ikon Tempat Sampah Putih Minimalis 2 (2).png"))); // NOI18N
        bSampah.addActionListener(this::bSampahActionPerformed);

        bTambahUkuran.setBackground(new java.awt.Color(223, 82, 127));
        bTambahUkuran.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        bTambahUkuran.setForeground(new java.awt.Color(255, 255, 255));
        bTambahUkuran.setText("Tambah Ukuran ");
        bTambahUkuran.addActionListener(this::bTambahUkuranActionPerformed);

        javax.swing.GroupLayout jPanel23Layout = new javax.swing.GroupLayout(jPanel23);
        jPanel23.setLayout(jPanel23Layout);
        jPanel23Layout.setHorizontalGroup(
            jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel23Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(bSampah, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(bTambahUkuran)
                .addContainerGap(15, Short.MAX_VALUE))
        );
        jPanel23Layout.setVerticalGroup(
            jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bTambahUkuran, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
            .addComponent(bSampah, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jPanel31.add(jPanel23, java.awt.BorderLayout.LINE_END);

        jLabel14.setFont(new java.awt.Font("Poppins", 1, 16)); // NOI18N
        jLabel14.setText("Rincian Ukuran & Jumlah");
        jLabel14.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 15, 1, 1));
        jPanel31.add(jLabel14, java.awt.BorderLayout.LINE_START);

        jPanel13.add(jPanel31, java.awt.BorderLayout.CENTER);

        jPanel33.setBackground(new java.awt.Color(252, 244, 246));
        jPanel33.setOpaque(false);
        jPanel33.setPreferredSize(new java.awt.Dimension(860, 10));

        javax.swing.GroupLayout jPanel33Layout = new javax.swing.GroupLayout(jPanel33);
        jPanel33.setLayout(jPanel33Layout);
        jPanel33Layout.setHorizontalGroup(
            jPanel33Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 693, Short.MAX_VALUE)
        );
        jPanel33Layout.setVerticalGroup(
            jPanel33Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );

        jPanel13.add(jPanel33, java.awt.BorderLayout.PAGE_START);

        jPanel5.add(jPanel13, java.awt.BorderLayout.PAGE_START);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setOpaque(false);
        jPanel6.setPreferredSize(new java.awt.Dimension(679, 50));

        jLabel18.setFont(new java.awt.Font("Poppins SemiBold", 0, 14)); // NOI18N
        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel18.setText("Jumlah Pesanan : ");

        jLabel7.setFont(new java.awt.Font("Poppins SemiBold", 0, 14)); // NOI18N
        jLabel7.setText("0");

        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/Lingkaran Merah Muda Transparan 1.png"))); // NOI18N

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel18)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(280, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                        .addGap(0, 8, Short.MAX_VALUE)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                            .addComponent(jLabel18, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap())
        );

        jPanel5.add(jPanel6, java.awt.BorderLayout.PAGE_END);

        pnlRincian.setBackground(new java.awt.Color(255, 255, 255));
        pnlRincian.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 16, 1, 16));
        pnlRincian.setLayout(new java.awt.BorderLayout());

        jPanel14.setLayout(new java.awt.BorderLayout());

        jPanel15.setBackground(new java.awt.Color(255, 255, 255));
        jPanel15.setPreferredSize(new java.awt.Dimension(647, 40));
        jPanel15.setLayout(new java.awt.GridLayout(1, 2, 16, 0));

        jPanel17.setBackground(new java.awt.Color(252, 244, 246));
        jPanel17.setLayout(new java.awt.BorderLayout());

        jLabel15.setBackground(new java.awt.Color(252, 244, 246));
        jLabel15.setFont(new java.awt.Font("Poppins", 1, 16)); // NOI18N
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setText("Ukuran ");
        jPanel17.add(jLabel15, java.awt.BorderLayout.CENTER);

        jPanel15.add(jPanel17);

        jPanel16.setBackground(new java.awt.Color(252, 244, 246));
        jPanel16.setLayout(new java.awt.BorderLayout());

        jLabel16.setFont(new java.awt.Font("Poppins", 1, 16)); // NOI18N
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel16.setText("Jumlah(pcs)");
        jPanel16.add(jLabel16, java.awt.BorderLayout.CENTER);

        jPanel15.add(jPanel16);

        jPanel14.add(jPanel15, java.awt.BorderLayout.PAGE_START);

        jPanel18.setBackground(new java.awt.Color(255, 255, 255));
        jPanel18.setLayout(new java.awt.GridLayout(1, 2, 16, 0));

        jPanel20.setBackground(new java.awt.Color(255, 255, 255));
        jPanel20.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));
        jPanel20.setLayout(new java.awt.BorderLayout());

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        jPanel21.setBackground(new java.awt.Color(255, 255, 255));
        jPanel21.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15));

        javax.swing.GroupLayout jPanel21Layout = new javax.swing.GroupLayout(jPanel21);
        jPanel21.setLayout(jPanel21Layout);
        jPanel21Layout.setHorizontalGroup(
            jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 406, Short.MAX_VALUE)
        );
        jPanel21Layout.setVerticalGroup(
            jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 170, Short.MAX_VALUE)
        );

        jScrollPane1.setViewportView(jPanel21);

        jPanel20.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel18.add(jPanel20);

        jPanel19.setBackground(new java.awt.Color(255, 255, 255));
        jPanel19.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));
        jPanel19.setLayout(new java.awt.BorderLayout());

        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        jPanel22.setBackground(new java.awt.Color(255, 255, 255));
        jPanel22.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15));

        javax.swing.GroupLayout jPanel22Layout = new javax.swing.GroupLayout(jPanel22);
        jPanel22.setLayout(jPanel22Layout);
        jPanel22Layout.setHorizontalGroup(
            jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 406, Short.MAX_VALUE)
        );
        jPanel22Layout.setVerticalGroup(
            jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 340, Short.MAX_VALUE)
        );

        jScrollPane2.setViewportView(jPanel22);

        jPanel19.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        jPanel18.add(jPanel19);

        jPanel14.add(jPanel18, java.awt.BorderLayout.CENTER);

        pnlRincian.add(jPanel14, java.awt.BorderLayout.CENTER);

        jPanel5.add(pnlRincian, java.awt.BorderLayout.CENTER);

        jPanel10.add(jPanel5, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel10, java.awt.BorderLayout.CENTER);

        jPanel2.add(jPanel3, java.awt.BorderLayout.CENTER);

        add(jPanel2, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void tSisaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tSisaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tSisaActionPerformed

    private void tNamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tNamaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tNamaActionPerformed

    private void bSampahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bSampahActionPerformed
        // TODO add your handling code here:
        hapusUkuran();
    }//GEN-LAST:event_bSampahActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        // TODO add your handling code here:
        simpan();
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalActionPerformed
        // TODO add your handling code here:
        kosongkan();
    }//GEN-LAST:event_btnBatalActionPerformed

    private void bTambahUkuranActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bTambahUkuranActionPerformed
        // TODO add your handling code here:
        tambahUkuran();
    }//GEN-LAST:event_bTambahUkuranActionPerformed

    private void tKainActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tKainActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tKainActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bSampah;
    private javax.swing.JButton bTambahUkuran;
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnSimpan;
    private com.toedter.calendar.JCalendar jCalendar1;
    private com.toedter.calendar.JDateChooser jDedline;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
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
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jRequest;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea2;
    private javax.swing.JPanel pnlRincian;
    private javax.swing.JPanel pnlTotal;
    private javax.swing.JTextField tBiaya;
    private javax.swing.JTextField tDp;
    private javax.swing.JTextField tItem;
    private javax.swing.JTextField tKain;
    private javax.swing.JTextField tModel;
    private javax.swing.JTextField tNama;
    private javax.swing.JTextField tSisa;
    private javax.swing.JTextField tTotal;
    private javax.swing.JTextField tWa;
    private javax.swing.JTextField tWarna;
    // End of variables declaration//GEN-END:variables
}
